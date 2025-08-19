package X;

import Y.ACListenerS43S0100000_6;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.os.Build;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.long_press_panel.LongPressPanelLauncher;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LongPressPanelOccasion;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.model.LongPressDialogConfig;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.material.model.MaterialStruct;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kVZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1326260kVZ extends C1326270kVa {
    public final TextView g;
    public final TextView h;
    public final DmtTextView i;
    public final DmtTextView j;
    public C0B92 k;
    public final boolean l;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C1326270kVa, X.InterfaceC1332560kfj
    public final void K0() {
        UrlModel cover;
        UrlModel dynamicCover;
        List<String> urlList;
        Video videoLJIILIIL;
        UrlModel dynamicCover2;
        UrlModel dynamicCover3;
        List<String> urlList2;
        super.K0();
        MaterialStruct materialStruct = (MaterialStruct) this.a;
        if (materialStruct == null) {
            return;
        }
        Video videoLJIILIIL2 = materialStruct.LJIILIIL();
        String str = null;
        if (videoLJIILIIL2 != null) {
            cover = videoLJIILIIL2.getCover();
        } else {
            cover = null;
        }
        this.c = false;
        Video videoLJIILIIL3 = materialStruct.LJIILIIL();
        if (videoLJIILIIL3 != null) {
            dynamicCover = videoLJIILIIL3.getDynamicCover();
        } else {
            dynamicCover = null;
        }
        if (dynamicCover != null && (videoLJIILIIL = materialStruct.LJIILIIL()) != null && (dynamicCover2 = videoLJIILIIL.getDynamicCover()) != null && dynamicCover2.getUrlList() != null) {
            Video videoLJIILIIL4 = materialStruct.LJIILIIL();
            if (videoLJIILIIL4 != null && (dynamicCover3 = videoLJIILIIL4.getDynamicCover()) != null && (urlList2 = dynamicCover3.getUrlList()) != null) {
                String str2 = urlList2.get(0);
                this.c = true;
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(str2);
                lightenImageRequestBuilderLoad.into(this.b);
                lightenImageRequestBuilderLoad.LIZJ();
                lightenImageRequestBuilderLoad.display(new DummyImageDisplayListener() { // from class: X.0kVb
                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onFailed(Uri uri, View view, Throwable th) {
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                        this.LIZIZ.b.setUserVisibleHint(true);
                        this.LIZIZ.LJLLI();
                    }
                });
                return;
            }
            return;
        }
        if (cover == null || (urlList = cover.getUrlList()) == null || urlList.isEmpty()) {
            return;
        }
        Intrinsics.checkNotNull(cover);
        List<String> urlList3 = cover.getUrlList();
        if (urlList3 != null) {
            str = urlList3.get(0);
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load((Object) str);
        lightenImageRequestBuilderLoad2.into(this.b);
        lightenImageRequestBuilderLoad2.display();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x014f  */
    @Override // X.C1326270kVa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void j2(com.ss.android.ugc.aweme.material.model.MaterialStruct r15) {
        /*
            Method dump skipped, instructions count: 363
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1326260kVZ.j2(com.ss.android.ugc.aweme.material.model.MaterialStruct):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0kVc] */
    public C1326260kVZ(View itemView, boolean z) {
        super(itemView, new Object() { // from class: X.0kVc
        });
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        float fLIZ = C901003Xh.LIZ(6.0f);
        int i = Build.VERSION.SDK_INT;
        itemView.setElevation(fLIZ);
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#40000000");
        if (i >= 28) {
            itemView.setOutlineSpotShadowColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
        }
        this.b = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.image);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(itemView, new View.OnLongClickListener() { // from class: X.0eOa
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view);
                }
                OperateMonitor.onLongClick(view, ViewOnLongClickListenerC1091290eOa.class.getName());
                return LIZ(this, view);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static boolean LIZ(ViewOnLongClickListenerC1091290eOa viewOnLongClickListenerC1091290eOa, View view) {
                MaterialStruct materialStruct;
                String simpleName;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",3,");
                        sb.append(viewOnLongClickListenerC1091290eOa.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tab3.tem.TemplateViewHolder$1", "com_ss_android_ugc_aweme_tabs_template_TemplateViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                }
                C1326260kVZ c1326260kVZ = viewOnLongClickListenerC1091290eOa.a;
                if (c1326260kVZ.l && (materialStruct = (MaterialStruct) c1326260kVZ.a) != null && C10W6.LIZJ().getVerificationType() == 6) {
                    LongPressDialogConfig.Builder builder = new LongPressDialogConfig.Builder();
                    builder.LJII("personal_homepage");
                    builder.LJIIIIZZ("prop_list");
                    builder.LIZLLL(R.style.__res_0x7f120784);
                    LongPressDialogConfig longPressDialogConfig = new LongPressDialogConfig(builder);
                    Context context = c1326260kVZ.itemView.getContext();
                    LongPressPanelParams.Companion.StyleMode styleMode = LongPressPanelParams.b1;
                    LongPressPanelParams longPressPanelParamsLIZ = LongPressPanelParams.Companion.LIZ(longPressDialogConfig, LongPressPanelOccasion.EXTRA_TEMPLATE_EFFECTIVE_TAB);
                    longPressPanelParamsLIZ.o = new C1090990eO6(null, materialStruct);
                    LongPressPanelLauncher.launch(context, longPressPanelParamsLIZ, (InterfaceC2238708j8<C21629419e5>) null);
                }
                if (Boolean.TRUE != null) {
                    return true;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS43S0100000_6(this, 592));
        this.g = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tv_title);
        this.h = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3id_res_0x7f0abfaa);
        this.i = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3gk_res_0x7f0abf60);
        this.j = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2e8_res_0x7f0ab8d9);
        this.l = z;
    }
}
