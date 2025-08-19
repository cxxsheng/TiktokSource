package X;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.InteractSceneType;
import com.ss.android.ugc.aweme.base.InteractStickerContainer;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.sticker.InteractStickerParams;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.data.NormalTrackTimeStamp;
import com.ss.ugc.aweme.ImageUrlStruct;
import com.ss.ugc.aweme.LiveShareInfoStruct;
import defpackage.v2;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0an2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C952690an2 extends FrameLayout implements InterfaceC1665500tKj {
    public final FrameLayout a;
    public InteractStickerStruct b;
    public Aweme c;
    public TextView d;
    public View e;
    public boolean f;

    @Override // X.InterfaceC1665500tKj
    public final void S9() {
    }

    @Override // X.InterfaceC1665500tKj
    public final void T9() {
    }

    @Override // X.InterfaceC1665500tKj
    public final void U9(boolean z) {
    }

    @Override // X.InterfaceC1665500tKj
    public final void X9(boolean z) {
    }

    @Override // X.InterfaceC1665500tKj
    public final ViewGroup.LayoutParams Z9() {
        return null;
    }

    @Override // X.InterfaceC1665500tKj
    public final void aa(boolean z) {
    }

    @Override // X.InterfaceC1665500tKj
    public final void clearData() {
    }

    @Override // X.InterfaceC1665500tKj
    public final void onDestroy() {
    }

    @Override // X.InterfaceC1665500tKj
    public final void onPause() {
    }

    @Override // X.InterfaceC1665500tKj
    public final void onRenderFirstFrame(String str) {
    }

    @Override // X.InterfaceC1665500tKj
    public final void LJIILLIIL() {
        C1338990kq6.LIZIZ(this);
    }

    @Override // X.InterfaceC1665500tKj
    public InteractStickerStruct getStruct() {
        return this.b;
    }

    public final int getVideoHeight() {
        Video video;
        Aweme aweme = this.c;
        if (aweme == null || (video = aweme.getVideo()) == null) {
            return 1;
        }
        Integer numValueOf = Integer.valueOf(video.getHeight());
        if (numValueOf.intValue() <= 0) {
            return 1;
        }
        return numValueOf.intValue();
    }

    public final int getVideoWidth() {
        Video video;
        Aweme aweme = this.c;
        if (aweme == null || (video = aweme.getVideo()) == null) {
            return 1;
        }
        Integer numValueOf = Integer.valueOf(video.getWidth());
        if (numValueOf.intValue() <= 0) {
            return 1;
        }
        return numValueOf.intValue();
    }

    public void setDefaultPosition(InteractStickerContainer interactStickerContainer) {
        C1338990kq6.LIZ(this, interactStickerContainer);
    }

    @Override // X.InterfaceC1665500tKj
    public final void ba(InteractStickerContainer container) {
        Intrinsics.checkNotNullParameter(container, "container");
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.l.LiveTagStickerView", "com_ss_android_ugc_aweme_sticker_live_LiveTagStickerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C952690an2(Context context) throws Throwable {
        TextView textView;
        super(context, null, -1);
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate((LayoutInflater) systemService, R.layout.__res_0x7f0d02f8, this, true);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.widget.FrameLayout");
        FrameLayout frameLayout = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        this.a = frameLayout;
        if (frameLayout != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id.o_v_res_0x7f0a660a);
        } else {
            textView = null;
        }
        this.d = textView;
        this.e = frameLayout != null ? GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id.o_q_res_0x7f0a6604) : null;
    }

    public final void LIZ(boolean z) {
        if (z) {
            TextView textView = this.d;
            if (textView != null) {
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.white));
            }
            if (this.f) {
                TextView textView2 = this.d;
                if (textView2 != null) {
                    textView2.setText(R.string.__res_0x7f1107b2);
                }
                View view = this.e;
                if (view != null) {
                    Context context = getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    view.setBackground(C727620SZh.LIZ(context));
                    return;
                }
                return;
            }
            TextView textView3 = this.d;
            if (textView3 != null) {
                textView3.setText(R.string.__res_0x7f1107d8);
            }
            View view2 = this.e;
            if (view2 == null) {
                return;
            }
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            view2.setBackground(C727620SZh.LIZIZ(context2));
            return;
        }
        View view3 = this.e;
        if (view3 != null) {
            Context context3 = getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context3.getResources(), R.color.__res_0x7f061236), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context3.getResources(), R.color.__res_0x7f061236)});
            gradientDrawable.setCornerRadius(UIUtils.dip2Px(context3, 2.0f));
            view3.setBackground(gradientDrawable);
        }
        TextView textView4 = this.d;
        if (textView4 != null) {
            textView4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f061237));
        }
        TextView textView5 = this.d;
        if (textView5 == null) {
            return;
        }
        textView5.setText(R.string.__res_0x7f1107ea);
    }

    @Override // X.InterfaceC1665500tKj
    public final void W9(InteractStickerStruct data, InteractStickerParams interactStickerParams, InteractSceneType interactSceneType, Aweme aweme, InterfaceC1666970tN6 callback) {
        boolean z;
        LiveShareInfoStruct liveShareInfoStruct;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(interactSceneType, "interactSceneType");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.b = data;
        this.c = aweme;
        LiveShareInfoStruct liveShareInfoStruct2 = data.liveShareInfo;
        boolean z2 = true;
        if (liveShareInfoStruct2 != null && liveShareInfoStruct2.status == 1000) {
            z = true;
        } else {
            z = false;
        }
        this.f = z;
        if (liveShareInfoStruct2 == null || (liveShareInfoStruct2.status != 2 && liveShareInfoStruct2.status != 1000)) {
            z2 = false;
        }
        LIZ(z2);
        InteractStickerStruct interactStickerStruct = this.b;
        if (interactStickerStruct != null && (liveShareInfoStruct = interactStickerStruct.liveShareInfo) != null) {
            LiveOuterService.LLLLLLIL().getLive().asyncCheckRoomStatus(liveShareInfoStruct.roomId, new InterfaceC279930ArM() { // from class: X.0an4
                @Override // X.InterfaceC279930ArM
                public final void onFailed() {
                }

                @Override // X.InterfaceC279930ArM
                public final void onSuccess(boolean z3) {
                    this.LIZ.LIZ(z3);
                }
            });
        }
    }

    @Override // X.InterfaceC1665500tKj
    public final void Y9(InteractStickerStruct struct, NormalTrackTimeStamp location, C1665620tKv containerPosition, InteractStickerContainer container, int i, int i2, Integer num) {
        PointF pointF;
        Aweme aweme;
        List<ImageUrlStruct> list;
        Aweme aweme2;
        List<ImageUrlStruct> list2;
        ImageUrlStruct imageUrlStruct;
        Intrinsics.checkNotNullParameter(struct, "struct");
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(containerPosition, "containerPosition");
        Intrinsics.checkNotNullParameter(container, "container");
        try {
            int screenWidth = ScreenUtils.getScreenWidth(getContext());
            int screenHeight = ScreenUtils.getScreenHeight(getContext());
            Aweme aweme3 = this.c;
            boolean z = true;
            if (aweme3 == null || aweme3.getAwemeType() != 68 || (aweme = this.c) == null || (list = aweme.images) == null || list.size() != 1 || ((aweme2 = this.c) != null && (list2 = aweme2.images) != null && (imageUrlStruct = (ImageUrlStruct) CollectionsKt___CollectionsKt.firstOrNull((List) list2)) != null && imageUrlStruct.video != null)) {
                z = false;
            }
            if (z && screenWidth <= i) {
                if (screenWidth * 16 > screenHeight * 9) {
                    pointF = new PointF((((getVideoWidth() * screenHeight) / getVideoHeight()) * location.getX()) + containerPosition.LIZJ + ((screenWidth - r4) / 2), (((screenHeight * location.getY()) + containerPosition.LIZLLL) - getHeight()) + ((i2 - screenHeight) / 2));
                } else {
                    int videoHeight = (getVideoHeight() * screenWidth) / getVideoWidth();
                    if (Math.abs((getVideoWidth() / getVideoHeight()) - 0.5625f) < 0.01f) {
                        pointF = new PointF((i * location.getX()) + containerPosition.LIZJ, ((i2 * location.getY()) + containerPosition.LIZLLL) - getHeight());
                    } else {
                        pointF = new PointF((screenWidth * location.getX()) + containerPosition.LIZJ + ((i - screenWidth) / 2), (((videoHeight * location.getY()) + containerPosition.LIZLLL) - getHeight()) + ((i2 - videoHeight) / 2));
                    }
                }
                if (location.getScale().floatValue() > 0.0f) {
                    Float scale = location.getScale();
                    Intrinsics.checkNotNullExpressionValue(scale, "getScale(...)");
                    setScaleX(scale.floatValue());
                    Float scale2 = location.getScale();
                    Intrinsics.checkNotNullExpressionValue(scale2, "getScale(...)");
                    setScaleY(scale2.floatValue());
                }
            } else {
                pointF = new PointF((i * location.getX()) + containerPosition.LIZJ, ((i2 * location.getY()) + containerPosition.LIZLLL) - getHeight());
                if (location.getScale().floatValue() > 0.0f) {
                    Float scale3 = location.getScale();
                    Intrinsics.checkNotNullExpressionValue(scale3, "getScale(...)");
                    setScaleX(scale3.floatValue());
                    Float scale4 = location.getScale();
                    Intrinsics.checkNotNullExpressionValue(scale4, "getScale(...)");
                    setScaleY(scale4.floatValue());
                }
            }
            setX(pointF.x);
            setY(pointF.y);
            setRotation(location.getRotation());
            setVisibility(0);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.st.l.LiveTagStickerView", "upos", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
