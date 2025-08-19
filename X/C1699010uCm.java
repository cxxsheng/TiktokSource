package X;

import X.C0XNL;
import X.C1699010uCm;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.jedi.arch.ISubscriber;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.experiment.ProfileDarkBgExp;
import com.ss.android.ugc.aweme.favorites.viewholder.MediaMixBaseViewHolder;
import com.ss.android.ugc.aweme.favorites.viewmodel.MediaMixAndNewMixListViewModel;
import com.ss.android.ugc.aweme.favorites.viewmodel.MediaMixAndNewMixState;
import com.ss.android.ugc.aweme.feed.model.MixStatisStruct;
import com.ss.android.ugc.aweme.feed.model.MixStatusStruct;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.payment.mix.IMixPaymentTagService;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.MixChargeStruct;
import defpackage.v2;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS506S0200000_33;
import kotlin.jvm.internal.ALambdaS970S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* renamed from: X.0uCm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1699010uCm extends MediaMixBaseViewHolder {
    @Override // com.ss.android.ugc.aweme.favorites.viewholder.MediaMixBaseViewHolder, com.bytedance.jedi.ext.adapter.JediSimpleViewHolder, com.bytedance.jedi.ext.adapter.JediViewHolder, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1699010uCm(ViewGroup parent) {
        super(parent);
        Intrinsics.checkNotNullParameter(parent, "parent");
    }

    @Override // com.ss.android.ugc.aweme.favorites.viewholder.MediaMixBaseViewHolder, com.bytedance.jedi.ext.adapter.JediSimpleViewHolder
    public final void onBind(Object item) throws Resources.NotFoundException {
        Drawable drawable;
        int i;
        String string;
        long j;
        MixStatusStruct mixStatusStruct;
        Object obj;
        String string2;
        Intrinsics.checkNotNullParameter(item, "item");
        if (item instanceof MixStruct) {
            final MixStruct mixStruct = (MixStruct) item;
            FrescoHelper.LJIIJJI(mixStruct.cover, (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.cover));
            String uid = null;
            boolean z = false;
            if (mixStruct.mixType == 2) {
                o2(mixStruct, "show");
                drawable = ContextCompat.getDrawable(this.itemView.getContext(), R.drawable.__res_0x7f085805);
                if (drawable != null) {
                    drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
                } else {
                    drawable = null;
                }
            } else {
                drawable = ContextCompat.getDrawable(this.itemView.getContext(), R.drawable.__res_0x7f0857a2);
            }
            String str = mixStruct.mixName;
            String str2 = "";
            if (str == null) {
                str = "";
            }
            i2(drawable, str);
            MixStatisStruct mixStatisStruct = mixStruct.statis;
            if (mixStatisStruct == null) {
                string = "";
            } else {
                Resources resources = this.itemView.getResources();
                if (mixStruct.mixType == 2) {
                    i = R.string.__res_0x7f115788;
                } else {
                    i = R.string.__res_0x7f115789;
                }
                string = resources.getString(i, C1HGI.LIZ(mixStatisStruct.playVV), C1HGI.LIZ(mixStatisStruct.updatedToEpisode));
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
            j2(string);
            MixStatisStruct mixStatisStruct2 = mixStruct.statis;
            if (mixStatisStruct2 != null) {
                j = mixStatisStruct2.hasUpdatedEpisode;
            } else {
                j = 0;
            }
            k2(j);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.fdv);
            if (mixStruct.mixType == 7) {
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                ViewExtensionsKt.LJIIIIZZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                ViewExtensionsKt.makeGone(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            }
            DuxTextView duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.rfi);
            DuxTextView duxTextView2 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.rf__res_0x7f0a7396);
            IMixPaymentTagService iMixPaymentTagServiceLIZIZ = C1698990uCk.LIZIZ();
            MixChargeStruct mixChargeStruct = mixStruct.chargeInfo;
            User user = mixStruct.author;
            if (user != null) {
                uid = user.getUid();
            }
            iMixPaymentTagServiceLIZIZ.LJ(duxTextView, mixChargeStruct, uid, true);
            C1698990uCk.LIZJ().LIZ(duxTextView2, mixStruct);
            C1698990uCk.LIZJ().LIZJ(duxTextView, duxTextView2);
            Lazy lazy = ProfileDarkBgExp.LIZ;
            ProfileDarkBgExp.LIZJ(this.itemView);
            ISubscriber.DefaultImpls.selectSubscribe$default(this, (JediViewModel) this.b.getValue(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.favorites.viewholder.MediaMixViewHolderV2$bindMix$1
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj2) {
                    return ((MediaMixAndNewMixState) obj2).getLastSeenMix();
                }
            }, null, new ALambdaS970S0100000_33(mixStruct, 27), 2, null);
            final DuxTextView duxTextView3 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.rf8);
            final TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._3xl_res_0x7f0ac215);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.favorites.viewholder.MediaMixViewHolderV2$bindMix$3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, MediaMixViewHolderV2$bindMix$3.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(MediaMixViewHolderV2$bindMix$3 mediaMixViewHolderV2$bindMix$3, View view) {
                    String simpleName;
                    MixStatisStruct mixStatisStruct3 = mixStruct.statis;
                    if (mixStatisStruct3 != null) {
                        mixStatisStruct3.hasUpdatedEpisode = 0L;
                    }
                    C1699010uCm c1699010uCm = this;
                    TextView textView2 = textView;
                    Intrinsics.checkNotNull(textView2);
                    c1699010uCm.m2((int) UIUtils.dip2Px(textView.getContext(), 0.0f), textView2);
                    textView.setVisibility(4);
                    textView.setText("");
                    duxTextView3.setVisibility(8);
                    C1699010uCm c1699010uCm2 = this;
                    c1699010uCm2.withState((JediViewModel) c1699010uCm2.b.getValue(), new ALambdaS506S0200000_33(this, mixStruct, 16));
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(mediaMixViewHolderV2$bindMix$3.toString());
                            sb.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fav1.vie.MediaMixViewHolderV2$bindMix$3", "com_ss_android_ugc_aweme_favorites_viewholder_MediaMixViewHolderV2$bindMix$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            MixStatusStruct mixStatusStruct2 = mixStruct.status;
            if ((mixStatusStruct2 != null && mixStatusStruct2.getStatus() == 4) || ((mixStatusStruct = mixStruct.status) != null && mixStatusStruct.getStatus() == 3)) {
                z = true;
            }
            MediaMixAndNewMixListViewModel mediaMixAndNewMixListViewModel = (MediaMixAndNewMixListViewModel) this.b.getValue();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            String str3 = ProfileManager.VERSION;
            if (j <= 0) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            linkedHashMap.put("if_hint", obj);
            if (z) {
                str3 = "0";
            }
            linkedHashMap.put("is_valid", str3);
            Integer numLIZ = C1694940u6D.LIZ(mixStruct);
            if (numLIZ != null && (string2 = numLIZ.toString()) != null) {
                str2 = string2;
            }
            linkedHashMap.put("ce_content_subtype", str2);
            mediaMixAndNewMixListViewModel.bl1(mixStruct, linkedHashMap);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void o2(com.ss.android.ugc.aweme.feed.model.MixStruct r11, java.lang.String r12) {
        /*
            r10 = this;
            com.ss.android.ugc.aweme.account.service.IAccountService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.get()
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = r0.userService()
            java.lang.String r1 = r0.getCurUserId()
            java.lang.String r3 = "livesdk_live_replay_compilation_entrance"
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r2 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            java.lang.String r0 = "user_id"
            r2.appendParam(r0, r1)
            com.ss.android.ugc.aweme.profile.model.User r0 = r11.author
            if (r0 == 0) goto L46
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.String r0 = r0.getUid()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L46
            java.lang.String r1 = "1"
        L2a:
            java.lang.String r0 = "is_anchor"
            r2.appendParam(r0, r1)
            java.lang.String r0 = "action_type"
            r2.appendParam(r0, r12)
            java.util.Map r4 = r2.builder()
            java.lang.String r5 = "com.ss.android.ugc.aweme.favorites.viewholder.MediaMixViewHolderV2"
            java.lang.String r6 = "com.ss.android.ugc.aweme.favorites.viewholder.MediaMixViewHolderV2"
            java.lang.String r7 = "mobPlaybackEntrance"
            java.lang.String r8 = "(Lcom/ss/android/ugc/aweme/feed/model/MixStruct;Ljava/lang/String;)V"
            java.lang.String r9 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r3, r4, r5, r6, r7, r8, r9)
            return
        L46:
            java.lang.String r1 = "0"
            goto L2a
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1699010uCm.o2(com.ss.android.ugc.aweme.feed.model.MixStruct, java.lang.String):void");
    }
}
