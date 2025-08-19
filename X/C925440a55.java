package X;

import Y.ACListenerS59S0100000_22;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv3.AnchorV3ParamKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.suggest.CommentExtraInfo;
import com.ss.android.ugc.aweme.discover.model.suggest.Params;
import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import defpackage.v2;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0a55, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C925440a55 extends FrameLayout {
    public final Room a;
    public final C925450a56 b;
    public final VHPreviewContext c;
    public final int d;
    public final SmartImageView e;
    public final DuxTextView f;

    public final int getIndex() {
        return this.d;
    }

    public final VHPreviewContext getPreviewContext() {
        return this.c;
    }

    public final Room getRoom() {
        return this.a;
    }

    public final C925450a56 getWordExtraInfo() {
        return this.b;
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.roo25.sea152", "com_ss_android_ugc_aweme_feed_widget_roombacksearchcard_SearchRoomBackSubCardView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C925440a55(Context context, Room room, C925450a56 c925450a56, VHPreviewContext previewContext, int i) {
        Word word;
        String ecomCoverImageUrl;
        String tagIcon;
        boolean z;
        String strOptString;
        String word2;
        Params params;
        CommentExtraInfo extraInfo;
        String awemeLiveStatus;
        Params params2;
        CommentExtraInfo extraInfo2;
        Params params3;
        CommentExtraInfo extraInfo3;
        List<Word> list;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(previewContext, "previewContext");
        this.a = room;
        this.b = c925450a56;
        this.c = previewContext;
        this.d = i;
        FrameLayout.inflate(context, R.layout.__res_0x7f0d2218, this);
        Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.root_view), "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.zcc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        SmartImageView smartImageView = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.zcd);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.e = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.zce);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.f = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        if (c925450a56 != null && (list = c925450a56.LJIILJJIL) != null) {
            word = (Word) CollectionsKt___CollectionsKt.getOrNull(list, i);
        } else {
            word = null;
        }
        if (word != null && (params3 = word.getParams()) != null && (extraInfo3 = params3.getExtraInfo()) != null) {
            ecomCoverImageUrl = extraInfo3.getEcomCoverImageUrl();
        } else {
            ecomCoverImageUrl = null;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new BaseImageUrlModel(CollectionsKt__CollectionsJVMKt.listOf(ecomCoverImageUrl)));
        lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
        lightenImageRequestBuilderLoad.into(smartImageView);
        lightenImageRequestBuilderLoad.display();
        if (word != null && (params2 = word.getParams()) != null && (extraInfo2 = params2.getExtraInfo()) != null) {
            tagIcon = extraInfo2.getTagIcon();
        } else {
            tagIcon = null;
        }
        if (tagIcon != null && tagIcon.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        String str = "";
        if (z) {
            strOptString = "";
        } else {
            try {
                strOptString = new JSONObject(tagIcon == null ? "" : tagIcon).optString("uri");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.roo25.sea152", "ana2tagicpar2", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        if (word != null && (params = word.getParams()) != null && (extraInfo = params.getExtraInfo()) != null && (awemeLiveStatus = extraInfo.getAwemeLiveStatus()) != null && awemeLiveStatus.equals(ProfileManager.VERSION) && AnchorV3ParamKt.isNotNullOrEmpty(strOptString)) {
            SmartImageView smartImageView2 = this.e;
            if (smartImageView2 != null) {
                smartImageView2.setVisibility(0);
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(new BaseImageUrlModel(CollectionsKt__CollectionsJVMKt.listOf(strOptString)));
            lightenImageRequestBuilderLoad2.intoImageView(this.e);
            lightenImageRequestBuilderLoad2.display();
        } else {
            SmartImageView smartImageView3 = this.e;
            if (smartImageView3 != null) {
                smartImageView3.setVisibility(8);
            }
        }
        DuxTextView duxTextView = this.f;
        if (duxTextView != null) {
            if (word != null && (word2 = word.getWord()) != null) {
                str = word2;
            }
            duxTextView.setText(str);
        }
        int iDip2Px = (int) UIUtils.dip2Px(context, 5.0f);
        int iDip2Px2 = (int) UIUtils.dip2Px(context, 10.0f);
        int iDip2Px3 = (int) UIUtils.dip2Px(context, 2.0f);
        Drawable drawable = ContextCompat.getDrawable(context, R.drawable.__res_0x7f0856d2);
        if (drawable != null) {
            drawable.setBounds(iDip2Px3, -iDip2Px, iDip2Px2 + iDip2Px3, iDip2Px);
        } else {
            drawable = null;
        }
        DuxTextView duxTextView2 = this.f;
        if (duxTextView2 != null) {
            duxTextView2.setCompoundDrawables(null, null, drawable, null);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS59S0100000_22(this, 40));
    }
}
