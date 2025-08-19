package X;

import O.O;
import android.graphics.PointF;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.sticker.data.NormalTrackTimeStamp;
import com.ss.android.ugc.aweme.teen.TeenInteractSticker;
import com.ss.android.ugc.aweme.teen.commonfeed.flashmob.FlashMobStickerPresenter;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kJD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC1318600kJD implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ FlashMobStickerPresenter a;

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        String trackList;
        NormalTrackTimeStamp normalTrackTimeStamp;
        Float fValueOf;
        ViewGroup viewGroup = this.a.i;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerRoot");
            viewGroup = null;
        }
        if (viewGroup.getWidth() != 0) {
            ViewGroup viewGroup2 = this.a.i;
            if (viewGroup2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stickerRoot");
                viewGroup2 = null;
            }
            if (viewGroup2.getHeight() != 0) {
                ViewGroup viewGroup3 = this.a.h;
                if (viewGroup3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("stickerContainer");
                    viewGroup3 = null;
                }
                if (viewGroup3.getWidth() != 0) {
                    ViewGroup viewGroup4 = this.a.h;
                    if (viewGroup4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("stickerContainer");
                        viewGroup4 = null;
                    }
                    if (viewGroup4.getHeight() != 0) {
                        ViewGroup viewGroup5 = this.a.i;
                        if (viewGroup5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("stickerRoot");
                            viewGroup5 = null;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewGroup5.getViewTreeObserver(), this);
                        TeenInteractSticker teenInteractSticker = this.a.r;
                        if (teenInteractSticker == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("flashMobSticker");
                            teenInteractSticker = null;
                        }
                        try {
                            Gson gsonLIZ = C09E0.LIZ();
                            if (teenInteractSticker != null) {
                                trackList = teenInteractSticker.getTrackList();
                            } else {
                                trackList = null;
                            }
                            List list = (List) gsonLIZ.fromJson(trackList, new TypeToken<List<? extends NormalTrackTimeStamp>>() { // from class: X.0kJG
                            }.getType());
                            if (list != null && (normalTrackTimeStamp = (NormalTrackTimeStamp) CollectionsKt___CollectionsKt.getOrNull(list, 0)) != null) {
                                FlashMobStickerPresenter flashMobStickerPresenter = this.a;
                                ViewGroup viewGroup6 = flashMobStickerPresenter.i;
                                if (viewGroup6 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("stickerRoot");
                                    viewGroup6 = null;
                                }
                                ViewGroup viewGroup7 = flashMobStickerPresenter.i;
                                if (viewGroup7 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("stickerRoot");
                                    viewGroup7 = null;
                                }
                                if (normalTrackTimeStamp.getScale().floatValue() > 0.0f) {
                                    fValueOf = normalTrackTimeStamp.getScale();
                                } else {
                                    fValueOf = Float.valueOf(1.0f);
                                }
                                viewGroup6.setPivotX(0.0f);
                                viewGroup6.setPivotY(0.0f);
                                float width = viewGroup7.getWidth();
                                Intrinsics.checkNotNull(fValueOf);
                                float fFloatValue = width * fValueOf.floatValue();
                                float height = viewGroup7.getHeight() * fValueOf.floatValue();
                                int screenWidth2 = ScreenUtils.getScreenWidth2(viewGroup6.getContext());
                                int windowContentHeight = ScreenUtils.getWindowContentHeight(QPresenterKt.getActivity(flashMobStickerPresenter));
                                ViewGroup viewGroup8 = flashMobStickerPresenter.h;
                                if (viewGroup8 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("stickerContainer");
                                    viewGroup8 = null;
                                }
                                float width2 = (viewGroup8.getWidth() - screenWidth2) / 2.0f;
                                ViewGroup viewGroup9 = flashMobStickerPresenter.h;
                                if (viewGroup9 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("stickerContainer");
                                    viewGroup9 = null;
                                }
                                ViewGroup.LayoutParams layoutParams = viewGroup9.getLayoutParams();
                                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                                int i = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
                                ViewGroup viewGroup10 = flashMobStickerPresenter.h;
                                if (viewGroup10 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("stickerContainer");
                                    viewGroup10 = null;
                                }
                                ViewGroup.LayoutParams layoutParams2 = viewGroup10.getLayoutParams();
                                Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                                int i2 = ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin;
                                ViewGroup viewGroup11 = flashMobStickerPresenter.h;
                                if (viewGroup11 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("stickerContainer");
                                    viewGroup11 = null;
                                }
                                float width3 = (((viewGroup11.getWidth() * normalTrackTimeStamp.getX()) + i) - (fFloatValue / 2.0f)) - width2;
                                ViewGroup viewGroup12 = flashMobStickerPresenter.h;
                                if (viewGroup12 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("stickerContainer");
                                    viewGroup12 = null;
                                }
                                PointF pointF = new PointF(width3, ((viewGroup12.getHeight() * normalTrackTimeStamp.getY()) + i2) - (height / 2.0f));
                                float fDp2px = UnitUtils.dp2px(8);
                                float fDp2px2 = UnitUtils.dp2px(60.0f);
                                float fDp2px3 = UnitUtils.dp2px(50.0f);
                                float fDp2px4 = UnitUtils.dp2px(186.0f);
                                if (pointF.x < fDp2px) {
                                    pointF.x = fDp2px;
                                }
                                if (pointF.y < fDp2px3) {
                                    pointF.y = fDp2px3;
                                }
                                float f = screenWidth2;
                                if (pointF.x + fFloatValue > f - fDp2px2) {
                                    pointF.x = (f - fFloatValue) - fDp2px2;
                                }
                                float f2 = windowContentHeight;
                                if (pointF.y + height > f2 - fDp2px4) {
                                    pointF.y = (f2 - height) - fDp2px4;
                                }
                                viewGroup6.setX(pointF.x + width2);
                                viewGroup6.setY(pointF.y);
                                if (normalTrackTimeStamp.getScale().floatValue() > 0.0f) {
                                    Float scale = normalTrackTimeStamp.getScale();
                                    Intrinsics.checkNotNullExpressionValue(scale, "getScale(...)");
                                    viewGroup6.setScaleX(scale.floatValue());
                                    Float scale2 = normalTrackTimeStamp.getScale();
                                    Intrinsics.checkNotNullExpressionValue(scale2, "getScale(...)");
                                    viewGroup6.setScaleY(scale2.floatValue());
                                }
                                viewGroup6.setRotation(normalTrackTimeStamp.getRotation());
                                viewGroup6.setVisibility(0);
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.com12.fla1.fla19", "gint4stiloc1", "java/lang/Exception", ProfileManager.VERSION);
                            CrashlyticsWrapper.log(5, "FlashMobStickerPresenter", O.C("getInteractStickerLocation: ", e.getMessage()));
                        }
                    }
                }
            }
        }
    }

    public ViewTreeObserverOnGlobalLayoutListenerC1318600kJD(FlashMobStickerPresenter flashMobStickerPresenter) {
        this.a = flashMobStickerPresenter;
    }
}
