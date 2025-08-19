package X;

import Y.ACListenerS16S0200000_2;
import android.content.res.Resources;
import android.view.View;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.apibean.SongListOwnerInfo;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import java.util.Arrays;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05am, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1422505am extends AbstractC1422705ao {
    public final boolean a;
    public final ImageView b;
    public final SmartImageView c;
    public final DmtTextView d;
    public final DmtTextView e;
    public final ImageView f;
    public C2189341AfZ g;
    public final Boolean h;

    @Override // X.AbstractC1422705ao
    public final void h2(C2189341AfZ showInfo) throws Resources.NotFoundException {
        String nickname;
        int i;
        String str;
        float f;
        Intrinsics.checkNotNullParameter(showInfo, "showInfo");
        this.g = showInfo;
        SmartImageView smartImageView = this.c;
        float f2 = 1.0f;
        if (smartImageView != null) {
            List<String> urlList = showInfo.LIZ.getPicUrl().getUrlList();
            if (urlList != null) {
                str = (String) CollectionsKt___CollectionsKt.first((List) urlList);
            } else {
                str = null;
            }
            smartImageView.setImageURI(str);
            GenericDraweeHierarchy hierarchy = smartImageView.getHierarchy();
            if (this.a) {
                int category = showInfo.LIZ.getCategory();
                if (category != 1) {
                    if (category != 7) {
                        hierarchy.setPlaceholderImage(R.drawable.__res_0x7f084508);
                        hierarchy.setFailureImage(R.drawable.__res_0x7f084508);
                    } else {
                        hierarchy.setPlaceholderImage(R.drawable.__res_0x7f08454f);
                        hierarchy.setFailureImage(R.drawable.__res_0x7f08454f);
                    }
                } else {
                    hierarchy.setPlaceholderImage(R.drawable.__res_0x7f084550);
                    hierarchy.setFailureImage(R.drawable.__res_0x7f084550);
                }
            } else {
                hierarchy.setPlaceholderImage(R.drawable.__res_0x7f084514);
                hierarchy.setFailureImage(R.drawable.__res_0x7f084514);
            }
            if (showInfo.LIZ.isInvalid()) {
                f = 0.5f;
            } else {
                f = 1.0f;
            }
            smartImageView.setAlpha(f);
        }
        DmtTextView dmtTextView = this.d;
        if (dmtTextView != null) {
            if (showInfo.LIZ.isInvalid()) {
                f2 = 0.2f;
            }
            dmtTextView.setAlpha(f2);
            dmtTextView.setText(showInfo.LIZ.getTitle());
        }
        DmtTextView dmtTextView2 = this.e;
        int i2 = 8;
        if (dmtTextView2 != null) {
            if (showInfo.LIZ.isInvalid()) {
                i = 8;
            } else {
                String string = this.itemView.getContext().getResources().getString(R.string.__res_0x7f11604c);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String str2 = String.format(string, Arrays.copyOf(new Object[]{Long.valueOf(showInfo.LIZ.getSongCount())}, 1));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str2);
                sb.append(" | ");
                SongListOwnerInfo ownerInfo = showInfo.LIZ.getOwnerInfo();
                if (ownerInfo == null || (nickname = ownerInfo.getNickname()) == null) {
                    nickname = "";
                }
                sb.append(nickname);
                String strRelease = StringBuilderCache.release(sb);
                Intrinsics.checkNotNullExpressionValue(strRelease, "toString(...)");
                dmtTextView2.setText(strRelease);
                i = 0;
            }
            dmtTextView2.setVisibility(i);
        }
        ImageView imageView = this.f;
        if (imageView != null) {
            if (showInfo.LIZ.getPrivacyStatus() == 0 && !showInfo.LIZ.isInvalid()) {
                i2 = 0;
            }
            imageView.setVisibility(i2);
        }
        if (C2189441Afj.LIZIZ(showInfo.LIZ) && showInfo.LIZ.getCategory() == 1 && Intrinsics.areEqual(this.h, Boolean.TRUE)) {
            ImageView imageView2 = this.b;
            if (imageView2 != null) {
                imageView2.setImageResource(R.drawable.__res_0x7f08457f);
            }
            ImageView imageView3 = this.b;
            if (imageView3 != null) {
                imageView3.setVisibility(0);
                return;
            }
            return;
        }
        ImageView imageView4 = this.b;
        if (imageView4 != null) {
            imageView4.setImageResource(R.drawable.__res_0x7f08453a);
        }
        ImageView imageView5 = this.b;
        if (imageView5 == null) {
            return;
        }
        imageView5.setVisibility(0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1422505am(final InterfaceC1421905ag interfaceC1421905ag, View itemView, boolean z) {
        Boolean boolValueOf;
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = z;
        this.b = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tpk);
        this.c = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tpj);
        this.d = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tpl);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tpm);
        this.e = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tpi);
        this.f = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.uob);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS16S0200000_2(interfaceC1421905ag, this, 459));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(itemView, new View.OnLongClickListener() { // from class: X.05af
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view);
                }
                OperateMonitor.onLongClick(view, ViewOnLongClickListenerC1421805af.class.getName());
                return LIZ(this, view);
            }

            public static boolean LIZ(ViewOnLongClickListenerC1421805af viewOnLongClickListenerC1421805af, View view) {
                String simpleName;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",3,");
                        sb.append(viewOnLongClickListenerC1421805af.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.pla6.userplaylist.DataViewHolder$2", "com_ss_android_ugc_aweme_dsp_playlist_userplaylist_DataViewHolder$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                }
                InterfaceC1421905ag interfaceC1421905ag2 = interfaceC1421905ag;
                Intrinsics.checkNotNull(interfaceC1421905ag2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.dsp.playlist.userplaylist.ItemClickListener");
                interfaceC1421905ag2.b0(this.g);
                if (Boolean.TRUE != null) {
                    return true;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        });
        if (interfaceC1421905ag != null) {
            boolValueOf = Boolean.valueOf(interfaceC1421905ag.x2());
        } else {
            boolValueOf = null;
        }
        this.h = boolValueOf;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            C2189431Afi.LIZLLL(R.color.__res_0x7f060040, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
    }
}
