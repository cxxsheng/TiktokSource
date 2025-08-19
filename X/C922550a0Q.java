package X;

import Y.ACListenerS35S0200000_22;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Part;
import com.bytedance.android.livesdkapi.depend.model.live.PreviewExtendArea;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.util.AwemeUtilsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import defpackage.v2;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0a0Q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C922550a0Q extends AbstractC923030a1C {
    public final Function0<Unit> g;
    public SmartImageView h;
    public final DmtTextView i;
    public final DmtTextView j;
    public final DmtTextView k;

    @Override // X.AbstractC923030a1C
    public String getTagString() {
        return "FeedLiveBottomExtendView";
    }

    public final Function0<Unit> getClickCallBack() {
        return this.g;
    }

    public final SmartImageView getMPreIcon() {
        return this.h;
    }

    @Override // X.AbstractC923030a1C
    public final void LJIIIIZZ() {
        DmtTextView dmtTextView = this.i;
        if (dmtTextView != null) {
            dmtTextView.setText((CharSequence) null);
        }
        DmtTextView dmtTextView2 = this.j;
        if (dmtTextView2 != null) {
            dmtTextView2.setText((CharSequence) null);
        }
        DmtTextView dmtTextView3 = this.k;
        if (dmtTextView3 != null) {
            dmtTextView3.setText((CharSequence) null);
        }
        SmartImageView smartImageView = this.h;
        if (smartImageView != null) {
            smartImageView.stopAnimation();
        }
    }

    public final void setMPreIcon(SmartImageView smartImageView) {
        this.h = smartImageView;
    }

    @Override // X.AbstractC923030a1C
    public void setClick(PreviewExtendArea previewExtendArea) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS35S0200000_22(previewExtendArea, this, 37));
    }

    @Override // X.AbstractC923030a1C, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.ext4.FeedLiveBottomExtendView", "com_ss_android_ugc_aweme_live_extend_FeedLiveBottomExtendView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.AbstractC923030a1C
    public final boolean LIZIZ(PreviewExtendArea previewExtendArea) {
        List<Part> midPart;
        List<Part> midPart2;
        Integer numValueOf;
        PreviewExtendArea data = getData();
        Integer numValueOf2 = null;
        if (data != null) {
            midPart = data.getMidPart();
        } else {
            midPart = null;
        }
        String strLIZLLL = AbstractC923030a1C.LIZLLL(midPart);
        if (previewExtendArea != null) {
            midPart2 = previewExtendArea.getMidPart();
        } else {
            midPart2 = null;
        }
        if (TextUtils.equals(strLIZLLL, AbstractC923030a1C.LIZLLL(midPart2))) {
            if (previewExtendArea != null) {
                numValueOf = Integer.valueOf(previewExtendArea.getExtendType());
            } else {
                numValueOf = null;
            }
            if (data != null) {
                numValueOf2 = Integer.valueOf(data.getExtendType());
            }
            if (Intrinsics.areEqual(numValueOf, numValueOf2)) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C922550a0Q(Context context, Function0 clickCallBack) throws Throwable {
        SmartImageView smartImageView;
        DmtTextView dmtTextView;
        DmtTextView dmtTextView2;
        super(context, R.layout.__res_0x7f0d091c, 8);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(clickCallBack, "clickCallBack");
        this.g = clickCallBack;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d091c, this, true);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ih0);
        } else {
            smartImageView = null;
        }
        this.h = smartImageView;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ih9);
        } else {
            dmtTextView = null;
        }
        this.i = dmtTextView;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            dmtTextView2 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ih8);
        } else {
            dmtTextView2 = null;
        }
        this.j = dmtTextView2;
        this.k = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null ? (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ih__res_0x7f0a3ad2) : null;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x007f A[LOOP:0: B:32:0x0079->B:34:0x007f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x014e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIZ(long r9, X.C1281390jLC r11) {
        /*
            Method dump skipped, instructions count: 337
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C922550a0Q.LJIIIZ(long, X.0jLC):void");
    }

    @Override // X.AbstractC923030a1C
    public final void LIZ(PreviewExtendArea previewExtendArea, Aweme aweme, String str) {
        int i;
        Room room;
        User author;
        IRoom room2;
        super.LIZ(previewExtendArea, aweme, str);
        List<String> urls = null;
        if (getMRoom() == null) {
            if (aweme != null && (author = aweme.getAuthor()) != null && (room2 = author.getRoom()) != null) {
                room = AwemeUtilsKt.toRoom(room2);
            } else {
                room = null;
            }
            setMRoom(room);
        }
        if (previewExtendArea == null) {
            return;
        }
        ImageModel extendIcon = previewExtendArea.getExtendIcon();
        if (extendIcon != null) {
            urls = extendIcon.getUrls();
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new BaseImageUrlModel(urls));
        lightenImageRequestBuilderLoad.autoPlayAnimations(true);
        lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
        lightenImageRequestBuilderLoad.into(this.h);
        lightenImageRequestBuilderLoad.display();
        List<Part> midPart = previewExtendArea.getMidPart();
        if (midPart != null && !midPart.isEmpty()) {
            if (C916520Zqh.LIZ) {
                if (LargeFontModeService.LIZ().getCurrentFontScale() > 1.0f) {
                    i = 16;
                } else {
                    i = 14;
                }
                LJI(this.i, this.j, this.k, midPart, true, i);
                return;
            }
            LJI(this.i, this.j, this.k, midPart, false, 0);
            return;
        }
        setVisibility(8);
    }
}
