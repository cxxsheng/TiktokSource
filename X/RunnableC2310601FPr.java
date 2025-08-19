package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckydog.api.stage.LuckyActivityStageManager;
import com.ss.android.ugc.aweme.global.config.settings.pojo.EffectTime;
import com.ss.android.ugc.aweme.global.config.settings.pojo.ResourceMaterial;
import com.ss.android.ugc.aweme.specact.experiment.MultiStageStartOptimize;
import com.ss.android.ugc.aweme.specact.pendant.manager.Reason;
import com.ss.android.ugc.aweme.specact.pendant.manager.multi_resource.HideLastWhenChangeResource;
import com.ss.android.ugc.aweme.specact.pendant.manager.multi_resource.LastResource2NullSettings;
import com.ss.android.ugc.aweme.specact.pendant.manager.multi_resource.MultiResourcesSelector;
import com.ss.android.ugc.aweme.specact.pendant.manager.multi_resource.PendantLastLabelOpt;
import com.ss.android.ugc.aweme.specact.utils.SpecActUtilImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.1FPr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class RunnableC2310601FPr implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ MultiResourcesSelector a;

    public RunnableC2310601FPr(MultiResourcesSelector multiResourcesSelector) {
        this.a = multiResourcesSelector;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        Object next;
        ResourceMaterial next2;
        ResourceMaterial resourceMaterialSomeDeepCopy;
        long startTime;
        ResourceMaterial resourceMaterial;
        ResourceMaterial resourceMaterial2;
        final MultiResourcesSelector multiResourcesSelector = this.a;
        multiResourcesSelector.getClass();
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        campaignLogger.d("selector", "getNextTimer() called");
        List<ResourceMaterial> list = multiResourcesSelector.LJIIIIZZ;
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            campaignLogger.d("selector", "ActivityTopic没有可用的Label");
            ResourceMaterial resourceMaterial3 = multiResourcesSelector.LJII;
            if (resourceMaterial3 != null && ((Number) HideLastWhenChangeResource.LIZ.getValue()).intValue() == 1) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getNextTimer没有可用的Label，但最近有正在展示挂件，将其隐藏 【1】： ");
                sb.append(resourceMaterial3);
                sb.append(" 指纹信息: ");
                LuckyActivityStageManager.INSTANCE.getClass();
                sb.append(LuckyActivityStageManager.LJ());
                campaignLogger.d("selector", StringBuilderCache.release(sb));
                multiResourcesSelector.LIZLLL(resourceMaterial3);
                multiResourcesSelector.LJII(0);
                if (((Number) PendantLastLabelOpt.LIZ.getValue()).intValue() == 1) {
                    multiResourcesSelector.LJII = null;
                }
            }
            Reason reason = C1108560eqR.LIZ;
            C1108560eqR.LIZ(Reason.MULTI_RESOURCE_LIST_EMPTY);
            return;
        }
        long serverTime = SpecActUtilImpl.LIZIZ().getServerTime();
        List<ResourceMaterial> list2 = multiResourcesSelector.LJIIIIZZ;
        ArrayList arrayList = new ArrayList();
        Iterator<ResourceMaterial> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        Iterator it2 = arrayList.iterator();
        while (true) {
            if (it2.hasNext()) {
                next = it2.next();
                EffectTime currentTime = ((ResourceMaterial) next).getCurrentTime();
                if (currentTime != null && currentTime.contains(serverTime)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        ResourceMaterial resourceMaterial4 = (ResourceMaterial) next;
        if (resourceMaterial4 == null || (resourceMaterialSomeDeepCopy = resourceMaterial4.someDeepCopy()) == null) {
            Iterator<ResourceMaterial> it3 = multiResourcesSelector.LJIIIIZZ.iterator();
            while (true) {
                if (it3.hasNext()) {
                    next2 = it3.next();
                    EffectTime currentTime2 = next2.getCurrentTime();
                    if (currentTime2 != null) {
                        startTime = currentTime2.getStartTime();
                    } else {
                        startTime = -1;
                    }
                    if (startTime > serverTime) {
                        break;
                    }
                } else {
                    next2 = null;
                    break;
                }
            }
            ResourceMaterial resourceMaterial5 = next2;
            if (resourceMaterial5 != null) {
                resourceMaterialSomeDeepCopy = resourceMaterial5.someDeepCopy();
            } else {
                resourceMaterialSomeDeepCopy = null;
            }
        }
        multiResourcesSelector.LJI = resourceMaterialSomeDeepCopy;
        CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
        campaignLogger2.d("selector", "找到当前阶段应该展示的ResourceMaterial: currentLabel = " + multiResourcesSelector.LJI + ", lastLable = " + multiResourcesSelector.LJII + ",  当前时间 " + C1149970fvE.LIZLLL(serverTime));
        final ResourceMaterial resourceMaterial6 = multiResourcesSelector.LJI;
        if (resourceMaterial6 != null) {
            EffectTime currentTime3 = resourceMaterial6.getCurrentTime();
            if (currentTime3 == null) {
                return;
            }
            long startTime2 = currentTime3.getStartTime() - serverTime;
            long endTime = currentTime3.getEndTime() - serverTime;
            long realStartTime = resourceMaterial6.getRealStartTime() - serverTime;
            campaignLogger2.d("selector", "当前活动 " + currentTime3 + " 距离开始时间是 " + startTime2 + " 结束是 " + endTime + "， 当前时间 " + C1149970fvE.LIZLLL(serverTime));
            if (resourceMaterial6.hasCountdown() && realStartTime > 0) {
                campaignLogger2.d("selector", "getNextTimer: 有倒计时且当前处于倒计时阶段，距离限时活动开始开始还剩 " + realStartTime);
                resourceMaterial6.setCountdownTime(Math.min(resourceMaterial6.getCountdownTime(), realStartTime));
            } else {
                campaignLogger2.d("selector", "getNextTimer: 无倒计时或当前处于不倒计时阶段，距离限时活动开始开始还剩 " + realStartTime);
                resourceMaterial6.setCountdownTime(0L);
            }
            if (((Boolean) MultiStageStartOptimize.LIZ.getValue()).booleanValue() && (resourceMaterial2 = multiResourcesSelector.LJII) != null && resourceMaterial6.isSame(resourceMaterial2)) {
                campaignLogger2.d("selector", "getNextTimer: 当前正在展示的阶段素材内容与要展示的素材相同，阶段素材不变，不进行定时器重置、showResource等操作");
                return;
            }
            campaignLogger2.d("selector", "getNextTimer: 更新阶段素材前，清除之前的计时器状态");
            C2310481FPf.LIZIZ.clear();
            C2310481FPf.LIZIZ = new CompositeDisposable();
            if (startTime2 > 0) {
                campaignLogger2.i("selector", "timeToStart 设置阶段开始倒计时");
                Reason reason2 = C1108560eqR.LIZ;
                C1108560eqR.LIZ(Reason.NOT_WITHIN_THE_ACTIVITY_TIME);
                MultiResourcesSelector.LJIIJ(startTime2, new Runnable() { // from class: X.1FQP
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        CampaignLogger.INSTANCE.i("selector", "timeToStart 阶段开始的倒计时结束，执行后续操作 showHint");
                        multiResourcesSelector.LJIIJJI(resourceMaterial6);
                    }
                });
                if (((Number) HideLastWhenChangeResource.LIZ.getValue()).intValue() == 1 && (resourceMaterial = multiResourcesSelector.LJII) != null) {
                    campaignLogger2.d("selector", "getNextTimer没有可用的Label，但最近有正在展示挂件，将其隐藏 【2】： " + resourceMaterial);
                    multiResourcesSelector.LIZLLL(resourceMaterial);
                    multiResourcesSelector.LJII(1);
                    if (((Number) PendantLastLabelOpt.LIZ.getValue()).intValue() == 1) {
                        multiResourcesSelector.LJII = null;
                    }
                }
            } else {
                campaignLogger2.i("selector", "timeToStart 不需要倒计时，活动已经在进行中，执行后续操作 showHint");
                multiResourcesSelector.LJIIJJI(resourceMaterial6);
            }
            if (endTime > 0) {
                campaignLogger2.i("selector", "timeToEnd 设置阶段结束倒计时");
                MultiResourcesSelector.LJIIJ(endTime, new Runnable() { // from class: X.1FQ1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        CampaignLogger campaignLogger3 = CampaignLogger.INSTANCE;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("timeToEnd 阶段结束的倒计时结束，执行后续操作 hideHint: ");
                        sb2.append(resourceMaterial6);
                        campaignLogger3.i("selector", StringBuilderCache.release(sb2));
                        multiResourcesSelector.LIZLLL(resourceMaterial6);
                        if (((Number) LastResource2NullSettings.LIZ.getValue()).intValue() == 1) {
                            multiResourcesSelector.LJII = null;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("timeToEnd 阶段结束的倒计时结束 lastLabel = null: ");
                            sb3.append(resourceMaterial6);
                            campaignLogger3.i("selector", StringBuilderCache.release(sb3));
                        }
                        MultiResourcesSelector multiResourcesSelector2 = multiResourcesSelector;
                        multiResourcesSelector2.getClass();
                        Schedulers.io().scheduleDirect(new RunnableC2310601FPr(multiResourcesSelector2));
                    }
                });
            }
            resourceMaterial6.setHasTimeCounted(true);
            return;
        }
        Reason reason3 = C1108560eqR.LIZ;
        C1108560eqR.LIZ(Reason.NOT_WITHIN_THE_ACTIVITY_TIME);
    }
}
