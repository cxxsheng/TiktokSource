package Y;

import X.C037A;
import X.C1740410vHY;
import X.C1740480vHf;
import X.C1740940vIP;
import X.C1741020vIX;
import X.C1741110vIg;
import X.C1741380vJ7;
import X.C1741410vJA;
import X.C1741500vJJ;
import X.C1741620vJV;
import X.C1741820vJp;
import X.C1741860vJt;
import X.C1742240vKV;
import X.C1742520vKx;
import X.C1743260vM9;
import X.C1745020vOz;
import X.C1844710xzm;
import X.C2177331A3c;
import X.InterfaceC1740140vH7;
import X.InterfaceC1742070vKE;
import android.content.Context;
import android.text.TextUtils;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.emoji.clonex.model.CloneXDataState;
import com.ss.android.ugc.aweme.emoji.clonex.model.CloneXEmojiRawData;
import com.ss.android.ugc.aweme.emoji.elfemoji.ElfEmojiDataManager;
import com.ss.android.ugc.aweme.emoji.emojichoose.model.Resources;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.panel.EmoticonSourceManager;
import com.ss.android.ugc.aweme.emoji.gifemoji.model.TrendingEmoji;
import com.ss.android.ugc.aweme.emoji.gifemoji.model.TrendingEmojisResponse;
import com.ss.android.ugc.aweme.emoji.mob.EmojiBusinessMobHelper;
import com.ss.android.ugc.aweme.emoji.model.CloneXEmoji;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.store.detail.ResourceDetailPreloadHelper;
import com.ss.android.ugc.aweme.im.service.IIMInternalService;
import com.ss.android.ugc.aweme.im.service.service.IImMiscService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public class AContinuationS314S0200000_34 implements Continuation {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // bolts.Continuation
    public final Object then(Task task) {
        switch (this.$t) {
            case 0:
                return then$0(this, task);
            case 1:
                return then$1(this, task);
            case 2:
                return then$2(this, task);
            case 3:
                return then$3(this, task);
            case 4:
                return then$4(this, task);
            case 5:
                return then$5(this, task);
            case 6:
                return then$6(this, task);
            case 7:
                return then$7(this, task);
            default:
                return null;
        }
    }

    public static final Object then$1(AContinuationS314S0200000_34 aContinuationS314S0200000_34, Task task) {
        CloneXEmojiRawData cloneXEmojiRawData;
        List<CloneXEmoji> allXEmojis;
        if (task != null) {
            cloneXEmojiRawData = (CloneXEmojiRawData) task.getResult();
        } else {
            cloneXEmojiRawData = null;
        }
        IMLog.i("fetchOnlyLocal");
        if (cloneXEmojiRawData != null && (allXEmojis = cloneXEmojiRawData.getAllXEmojis()) != null && !allXEmojis.isEmpty()) {
            if (cloneXEmojiRawData == null) {
                return null;
            }
            C1743260vM9 c1743260vM9 = (C1743260vM9) aContinuationS314S0200000_34.l1;
            cloneXEmojiRawData.setState(CloneXDataState.NORMAL);
            c1743260vM9.LIZ.LIZ(cloneXEmojiRawData, null);
            return Unit.INSTANCE;
        }
        Runnable runnable = (Runnable) aContinuationS314S0200000_34.l0;
        if (runnable == null) {
            return null;
        }
        runnable.run();
        return Unit.INSTANCE;
    }

    public static final Object then$3(AContinuationS314S0200000_34 aContinuationS314S0200000_34, Task task) {
        InterfaceC1740140vH7 interfaceC1740140vH7 = ((EmoticonSourceManager) aContinuationS314S0200000_34.l0).LIZIZ;
        List<String> list = (List) aContinuationS314S0200000_34.l1;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            Integer num = EmoticonSourceManager.LJFF.get(obj);
            if (num == null || num.intValue() != -1) {
                arrayList.add(obj);
            }
        }
        interfaceC1740140vH7.LJ(list, arrayList);
        return null;
    }

    public static final Object then$4(AContinuationS314S0200000_34 aContinuationS314S0200000_34, Task task) {
        BaseResponse baseResponse;
        Intrinsics.checkNotNullParameter(task, "task");
        if (task.isCompleted()) {
            if (task.getError() == null && (baseResponse = (BaseResponse) task.getResult()) != null && baseResponse.status_code == 0) {
                ((Resources) aContinuationS314S0200000_34.l1).setAdd(false);
                Lazy lazy = ResourceDetailPreloadHelper.LIZ;
                ResourceDetailPreloadHelper.LIZ(Long.valueOf(((Resources) aContinuationS314S0200000_34.l1).getId()));
                C1741020vIX.LIZ.LJI((Resources) aContinuationS314S0200000_34.l1);
                ((Function1) aContinuationS314S0200000_34.l0).invoke(Boolean.TRUE);
                Lazy lazy2 = EmojiBusinessMobHelper.LIZ;
                HashMap map = new HashMap();
                Resources resources = (Resources) aContinuationS314S0200000_34.l1;
                map.put("action_type", "delete");
                map.put("emoji_set_id", String.valueOf(resources.getId()));
                EmojiBusinessMobHelper.LJJI(map);
                return null;
            }
            ((Function1) aContinuationS314S0200000_34.l0).invoke(Boolean.FALSE);
            return null;
        }
        return null;
    }

    public static final Object then$2(AContinuationS314S0200000_34 aContinuationS314S0200000_34, Task task) {
        List<TrendingEmoji> listEmptyList;
        boolean z;
        List<TrendingEmoji> listLIZ;
        ((C1741500vJJ) aContinuationS314S0200000_34.l0).LIZ();
        if (task != null && task.isCompleted()) {
            try {
                TrendingEmojisResponse trendingEmojisResponse = (TrendingEmojisResponse) task.getResult();
                if (trendingEmojisResponse != null && trendingEmojisResponse.status_code == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    C1741380vJ7 c1741380vJ7LJJLIIIJLJLI = trendingEmojisResponse.LJJLIIIJLJLI();
                    if (c1741380vJ7LJJLIIIJLJLI != null && (listLIZ = c1741380vJ7LJJLIIIJLJLI.LIZ()) != null && !listLIZ.isEmpty()) {
                        C1741380vJ7 c1741380vJ7LJJLIIIJLJLI2 = trendingEmojisResponse.LJJLIIIJLJLI();
                        if (c1741380vJ7LJJLIIIJLJLI2 == null || (listEmptyList = c1741380vJ7LJJLIIIJLJLI2.LIZ()) == null) {
                            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                        }
                        try {
                            Iterator<TrendingEmoji> it = listEmptyList.iterator();
                            while (it.hasNext()) {
                                it.next().setLogPb(trendingEmojisResponse.getLogPb());
                            }
                            C2177331A3c.LJ(((C1741110vIg) aContinuationS314S0200000_34.l1).LJII(), listEmptyList);
                            ((C1741500vJJ) aContinuationS314S0200000_34.l0).LIZIZ("gif_doudi_fetch", null, true);
                        } catch (Exception e) {
                            e = e;
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.em.emo1.pag.gif3.GifEmojiSource$tryLoadEmojis$3", "the2", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            ((C1741110vIg) aContinuationS314S0200000_34.l1).LJIIJJI(listEmptyList);
                            return null;
                        }
                    } else {
                        ((C1741500vJJ) aContinuationS314S0200000_34.l0).LIZIZ("gif_doudi_fetch", "response data is empty", false);
                    }
                } else {
                    ((C1741500vJJ) aContinuationS314S0200000_34.l0).LIZIZ("gif_doudi_fetch", "response is wrong", false);
                }
                listEmptyList = null;
            } catch (Exception e2) {
                e = e2;
                listEmptyList = null;
            }
        } else {
            listEmptyList = null;
        }
        ((C1741110vIg) aContinuationS314S0200000_34.l1).LJIIJJI(listEmptyList);
        return null;
    }

    public static final Object then$6(AContinuationS314S0200000_34 aContinuationS314S0200000_34, Task task) {
        BaseResponse baseResponse;
        Intrinsics.checkNotNullParameter(task, "task");
        if (task.isCompleted()) {
            if (task.getError() == null && (baseResponse = (BaseResponse) task.getResult()) != null && baseResponse.status_code == 0) {
                if (((Resources) aContinuationS314S0200000_34.l1).getStickerType() == 23) {
                    IMLog2.LIZ(IMModuleTag.IM_ELF_EMOJI, "delete elfemoji", null);
                    PlatformAbility.LIZIZ.getAccount().getCurUser().setElfEmojiStatus(2);
                    ElfEmojiDataManager.LIZ.clear();
                    ElfEmojiDataManager.LIZIZ.clear();
                    new C1741620vJV();
                    C1741620vJV.LIZ(null);
                    IIMInternalService.Companion.getClass();
                    IImMiscService miscService = C1844710xzm.LIZ().getMiscService();
                    if (miscService != null) {
                        miscService.forceRefreshActionBar();
                    }
                }
                C1741020vIX.LIZ.LJI((Resources) aContinuationS314S0200000_34.l1);
                Lazy lazy = ResourceDetailPreloadHelper.LIZ;
                ResourceDetailPreloadHelper.LIZ(Long.valueOf(((Resources) aContinuationS314S0200000_34.l1).getId()));
                ((Function1) aContinuationS314S0200000_34.l0).invoke(Boolean.TRUE);
            } else {
                ((Function1) aContinuationS314S0200000_34.l0).invoke(Boolean.FALSE);
            }
            Lazy lazy2 = EmojiBusinessMobHelper.LIZ;
            HashMap map = new HashMap();
            Resources resources = (Resources) aContinuationS314S0200000_34.l1;
            map.put("action_type", "delete");
            map.put("emoji_set_id", String.valueOf(resources.getId()));
            EmojiBusinessMobHelper.LJJI(map);
        }
        return null;
    }

    public static final Object then$7(AContinuationS314S0200000_34 aContinuationS314S0200000_34, Task task) {
        boolean z;
        List<TrendingEmoji> listLIZ;
        List<TrendingEmoji> listEmptyList;
        ((C1741500vJJ) aContinuationS314S0200000_34.l0).LIZ();
        List<TrendingEmoji> list = null;
        if (task != null && task.isCompleted()) {
            try {
                TrendingEmojisResponse trendingEmojisResponse = (TrendingEmojisResponse) task.getResult();
                if (trendingEmojisResponse != null && trendingEmojisResponse.status_code == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    C1741380vJ7 c1741380vJ7LJJLIIIJLJLI = trendingEmojisResponse.LJJLIIIJLJLI();
                    if (c1741380vJ7LJJLIIIJLJLI != null && (listLIZ = c1741380vJ7LJJLIIIJLJLI.LIZ()) != null && !listLIZ.isEmpty()) {
                        C1741380vJ7 c1741380vJ7LJJLIIIJLJLI2 = trendingEmojisResponse.LJJLIIIJLJLI();
                        if (c1741380vJ7LJJLIIIJLJLI2 == null || (listEmptyList = c1741380vJ7LJJLIIIJLJLI2.LIZ()) == null) {
                            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                        }
                        try {
                            Iterator<TrendingEmoji> it = listEmptyList.iterator();
                            while (it.hasNext()) {
                                it.next().setLogPb(trendingEmojisResponse.getLogPb());
                            }
                            List<Emoji> list2 = C1740480vHf.LIZ;
                            ((ArrayList) list2).clear();
                            ((ArrayList) list2).addAll(listEmptyList);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("GIF_EMOJIS");
                            sb.append(C1740940vIP.LIZLLL());
                            C2177331A3c.LJ(StringBuilderCache.release(sb), listEmptyList);
                            ((C1741500vJJ) aContinuationS314S0200000_34.l0).LIZIZ("gif_doudi_fetch", null, true);
                            list = listEmptyList;
                        } catch (Exception e) {
                            e = e;
                            list = listEmptyList;
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.em.gif43.TrendingDataHelper$fetchNet$1", "the2", "java/lang/Exception", ProfileManager.VERSION);
                            IMLog.e(e);
                            ThreadUtils.LIZIZ(new C037A((Function1) aContinuationS314S0200000_34.l1, list));
                            return Unit.INSTANCE;
                        }
                    } else {
                        ((C1741500vJJ) aContinuationS314S0200000_34.l0).LIZIZ("gif_doudi_fetch", "response data is empty", false);
                    }
                } else {
                    ((C1741500vJJ) aContinuationS314S0200000_34.l0).LIZIZ("gif_doudi_fetch", "response is wrong", false);
                }
            } catch (Exception e2) {
                e = e2;
            }
        }
        ThreadUtils.LIZIZ(new C037A((Function1) aContinuationS314S0200000_34.l1, list));
        return Unit.INSTANCE;
    }

    public static final Object then$0(AContinuationS314S0200000_34 aContinuationS314S0200000_34, Task task) {
        BaseResponse baseResponse;
        String string;
        Resources next;
        List<Emoji> mutableList;
        String string2;
        boolean z;
        Object obj = null;
        if (task != null && task.isCompleted()) {
            baseResponse = (BaseResponse) task.getResult();
        } else {
            baseResponse = null;
        }
        C1741820vJp c1741820vJp = new C1741820vJp();
        if (baseResponse != null) {
            c1741820vJp.LIZJ = baseResponse.status_msg;
            if (baseResponse.status_code == 0) {
                z = true;
            } else {
                z = false;
            }
            c1741820vJp.LIZ = z;
        }
        if (c1741820vJp.LIZ) {
            C1741020vIX c1741020vIX = C1741020vIX.LIZ;
            Emoji emoji = (Emoji) aContinuationS314S0200000_34.l0;
            synchronized (c1741020vIX) {
                Intrinsics.checkNotNullParameter(emoji, "emoji");
                Iterator<Resources> it = C1741020vIX.LIZJ.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (next.getId() == emoji.getResourcesId()) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                Resources resources = next;
                if (resources != null) {
                    List<Emoji> list = C1741020vIX.LIZIZ.get(resources);
                    if (list != null && (mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list)) != null) {
                        Iterator<T> it2 = mutableList.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                break;
                            }
                            Object next2 = it2.next();
                            if (((Emoji) next2).getId() == emoji.getId()) {
                                obj = next2;
                                break;
                            }
                        }
                        Emoji emoji2 = (Emoji) obj;
                        if (emoji2 != null) {
                            mutableList.remove(emoji2);
                            if (mutableList.isEmpty()) {
                                c1741020vIX.LJI(resources);
                                Lazy lazy = ResourceDetailPreloadHelper.LIZ;
                                ResourceDetailPreloadHelper.LIZ(Long.valueOf(resources.getId()));
                            } else {
                                resources.setStickerList(mutableList);
                                C1741020vIX.LIZIZ.put(resources, mutableList);
                                Iterator<InterfaceC1742070vKE> it3 = C1741020vIX.LIZLLL.iterator();
                                while (it3.hasNext()) {
                                    it3.next().LIZ(new C1740410vHY(new C1741410vJA(CollectionsKt__CollectionsJVMKt.listOf(Long.valueOf(resources.getId())))));
                                }
                            }
                            Task.callInBackground(new Callable() { // from class: X.0vJ4
                                @Override // java.util.concurrent.Callable
                                public final Object call() {
                                    C1740370vHU.LIZIZ(C1741020vIX.LIZJ);
                                    return Unit.INSTANCE;
                                }
                            });
                        }
                    }
                }
            }
            DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
            Context context = (Context) aContinuationS314S0200000_34.l1;
            if (TextUtils.isEmpty(c1741820vJp.LIZJ)) {
                string2 = ((Context) aContinuationS314S0200000_34.l1).getString(R.string.__res_0x7f112b00);
            } else {
                string2 = c1741820vJp.LIZJ;
            }
            DuxToastV2.makeShowSystemToast$default(duxToastV2, context, string2, null, null, 0, false, null, false, 252, null);
            return c1741820vJp;
        }
        Context context2 = (Context) aContinuationS314S0200000_34.l1;
        if (TextUtils.isEmpty(c1741820vJp.LIZJ)) {
            string = ((Context) aContinuationS314S0200000_34.l1).getString(R.string.__res_0x7f112af5);
        } else {
            string = c1741820vJp.LIZJ;
        }
        C1745020vOz.LIZJ(context2, string, 12);
        return c1741820vJp;
    }

    public static final Object then$5(AContinuationS314S0200000_34 aContinuationS314S0200000_34, Task task) {
        String strRelease;
        Intrinsics.checkNotNullParameter(task, "task");
        if (task.getResult() != null) {
            C1741020vIX c1741020vIX = C1741020vIX.LIZ;
            List<Resources> list = (List) task.getResult();
            synchronized (c1741020vIX) {
                if (list != null) {
                    if (!list.isEmpty() && C1741020vIX.LIZIZ.size() > 0) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        C1741020vIX.LIZJ.clear();
                        for (Resources resources : list) {
                            resources.setType("STORE");
                            C1741020vIX.LIZJ.add(resources);
                            List<Emoji> listEmptyList = C1741020vIX.LIZIZ.get(resources);
                            if (listEmptyList == null) {
                                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                            }
                            linkedHashMap.put(resources, listEmptyList);
                        }
                        LinkedHashMap<Resources, List<Emoji>> linkedHashMap2 = C1741020vIX.LIZIZ;
                        linkedHashMap2.clear();
                        linkedHashMap2.putAll(linkedHashMap);
                        EventBusWrapper.post(new C1741860vJt(-1L, 3));
                    }
                }
            }
        }
        Lazy lazy = EmojiBusinessMobHelper.LIZ;
        HashMap map = new HashMap();
        C1742520vKx c1742520vKx = (C1742520vKx) aContinuationS314S0200000_34.l0;
        List list2 = (List) aContinuationS314S0200000_34.l1;
        map.put("action_type", "reorder");
        c1742520vKx.getClass();
        Intrinsics.checkNotNullParameter(list2, "list");
        Iterator it = list2.iterator();
        String strRelease2 = "{";
        int i = 1;
        while (it.hasNext()) {
            Resources resources2 = ((C1742240vKV) it.next()).LIZIZ;
            if (resources2 != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strRelease2);
                if (i != 1) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(',');
                    sb2.append(resources2.getId());
                    sb2.append(':');
                    sb2.append(i);
                    strRelease = StringBuilderCache.release(sb2);
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(resources2.getId());
                    sb3.append(':');
                    sb3.append(i);
                    strRelease = StringBuilderCache.release(sb3);
                }
                sb.append(strRelease);
                strRelease2 = StringBuilderCache.release(sb);
                i++;
            }
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(strRelease2);
        sb4.append('}');
        map.put("reorder_info", StringBuilderCache.release(sb4));
        EmojiBusinessMobHelper.LJJI(map);
        return null;
    }

    public AContinuationS314S0200000_34(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj2;
        this.l1 = obj;
    }
}
