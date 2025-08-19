package X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.drawee.view.DraweeView;
import com.ss.android.ugc.aweme.aggregation.viewholder.AggregatedItemSlidesViewHolder;
import com.ss.android.ugc.aweme.aggregation.viewholder.AggregatedItemVideoViewHolder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.closefriends.service.MomentService;
import com.ss.android.ugc.aweme.feed.adapter.FeedImageViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.quick.presenter.photos.InteractTagViewGroup;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.ugc.aweme.ImageUrlStruct;
import com.ss.ugc.aweme.NowPostInfo;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0tB9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1659560tB9 {
    public static final /* synthetic */ int LIZ = 0;

    public static long LIZ(Aweme aweme) {
        long duration;
        if (aweme == null) {
            return 300L;
        }
        if (!PhotosService.LIZIZ.LIZ() || aweme.getAwemeType() != 68) {
            Video video = aweme.getVideo();
            if (video != null) {
                duration = video.getDuration();
            } else {
                duration = 0;
            }
            try {
                Integer videoPlayProgressCount = C01Z8.LIZIZ.LIZ.getVideoPlayProgressCount();
                if (videoPlayProgressCount.intValue() >= 100 && videoPlayProgressCount.intValue() <= 1000 && duration > 29000) {
                    Intrinsics.checkNotNull(videoPlayProgressCount);
                    long jIntValue = duration / videoPlayProgressCount.intValue();
                    if (jIntValue > 50) {
                        return jIntValue;
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ag.uti.sto13", "gsto3pro2int6", "java/lang/Throwable", ProfileManager.VERSION);
                return 300L;
            }
        }
        return 300L;
    }

    public static void LIZLLL(View view, Aweme aweme) {
        DraweeView draweeView;
        GenericDraweeHierarchy genericDraweeHierarchy;
        DraweeView draweeView2;
        GenericDraweeHierarchy genericDraweeHierarchy2;
        if (C21629519e6.LJIJI(aweme)) {
            RoundingParams roundingParamsFromCornersRadius = RoundingParams.fromCornersRadius(MomentService.INSTANCE.LJJIJIIJIL());
            if ((view instanceof SmartImageView) && (draweeView2 = (DraweeView) view) != null && (genericDraweeHierarchy2 = (GenericDraweeHierarchy) draweeView2.getHierarchy()) != null) {
                genericDraweeHierarchy2.setRoundingParams(roundingParamsFromCornersRadius);
                return;
            }
            return;
        }
        if (!(view instanceof SmartImageView) || (draweeView = (DraweeView) view) == null || (genericDraweeHierarchy = (GenericDraweeHierarchy) draweeView.getHierarchy()) == null) {
            return;
        }
        genericDraweeHierarchy.setRoundingParams(null);
    }

    public static boolean LIZIZ(Aweme aweme, boolean z, IFeedViewHolder iFeedViewHolder) {
        if (C21629519e6.LJJIJ(aweme)) {
            return iFeedViewHolder instanceof FeedImageViewHolder;
        }
        if (aweme != null && aweme.getAwemeType() == 68) {
            if (z) {
                return iFeedViewHolder instanceof AggregatedItemSlidesViewHolder;
            }
            return PhotosService.LIZIZ.LJJJLIIL(iFeedViewHolder);
        }
        if (C21629519e6.LJIJI(aweme)) {
            return MomentService.INSTANCE.LJJ().LIZ(aweme, iFeedViewHolder);
        }
        if (!z) {
            return true;
        }
        return iFeedViewHolder instanceof AggregatedItemVideoViewHolder;
    }

    public static void LIZJ(final Aweme aweme, final SmartImageView smartImageView, final View view) {
        int width;
        int i;
        ImageUrlStruct imageUrlStruct;
        ImageUrlStruct imageUrlStruct2;
        int iIntValue;
        UrlModel cover;
        Integer height;
        UrlModel cover2;
        Integer width2;
        ImageUrlStruct imageUrlStruct3;
        if (smartImageView != null && aweme != null) {
            final Ref.IntRef intRef = new Ref.IntRef();
            final Ref.IntRef intRef2 = new Ref.IntRef();
            int height2 = 0;
            if (C21629519e6.LJIJI(aweme)) {
                NowPostInfo nowPostInfo = aweme.nowPostInfo;
                if (nowPostInfo != null && (imageUrlStruct3 = nowPostInfo.imageCompositeEnlargeFront) != null) {
                    intRef2.element = imageUrlStruct3.width;
                    int i2 = imageUrlStruct3.height;
                    intRef.element = i2;
                    if (intRef2.element == 0 && i2 == 0) {
                        intRef2.element = 3;
                        intRef.element = 4;
                    }
                } else {
                    Video video = aweme.getVideo();
                    if (video != null && (cover2 = video.getCover()) != null && (width2 = cover2.getWidth()) != null) {
                        iIntValue = width2.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    intRef2.element = iIntValue;
                    Video video2 = aweme.getVideo();
                    if (video2 != null && (cover = video2.getCover()) != null && (height = cover.getHeight()) != null) {
                        height2 = height.intValue();
                    }
                    intRef.element = height2;
                }
            } else if (C21629519e6.LJJJIL(aweme)) {
                List<ImageUrlStruct> list = aweme.images;
                if (list != null && (imageUrlStruct2 = (ImageUrlStruct) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null) {
                    i = imageUrlStruct2.width;
                } else {
                    i = 0;
                }
                intRef2.element = i;
                List<ImageUrlStruct> list2 = aweme.images;
                if (list2 != null && (imageUrlStruct = (ImageUrlStruct) CollectionsKt___CollectionsKt.firstOrNull((List) list2)) != null) {
                    height2 = imageUrlStruct.height;
                }
                intRef.element = height2;
            } else {
                Video video3 = aweme.getVideo();
                if (video3 != null) {
                    width = video3.getWidth();
                } else {
                    width = 0;
                }
                intRef2.element = width;
                Video video4 = aweme.getVideo();
                if (video4 != null) {
                    height2 = video4.getHeight();
                }
                intRef.element = height2;
            }
            if (intRef2.element > 0 && intRef.element > 0) {
                if (C21629519e6.LJJJIL(aweme)) {
                    if (view != null) {
                        view.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0tGz
                            @Override // android.view.View.OnLayoutChangeListener
                            public final void onLayoutChange(View view2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
                                int i11;
                                int i12;
                                if (i3 == i7 && i5 == i9 && i4 == i8 && i6 == i10) {
                                    view.removeOnLayoutChangeListener(this);
                                    return;
                                }
                                View view3 = smartImageView;
                                Pair pair = new Pair(Integer.valueOf(view.getWidth()), Integer.valueOf(view.getHeight()));
                                Pair pair2 = new Pair(Integer.valueOf(intRef2.element), Integer.valueOf(intRef.element));
                                float fLJJJJLL = PhotosService.LIZIZ.LJJJJLL();
                                Intrinsics.checkNotNullParameter(view3, "view");
                                int iIntValue2 = ((Number) pair.getSecond()).intValue();
                                int iIntValue3 = ((Number) pair.getFirst()).intValue();
                                int iIntValue4 = ((Number) pair2.getSecond()).intValue();
                                int iIntValue5 = ((Number) pair2.getFirst()).intValue();
                                if (iIntValue4 > 0 && iIntValue5 > 0 && iIntValue3 > 0) {
                                    float f = (iIntValue5 * 1.0f) / (iIntValue4 * 1.0f);
                                    ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER_CROP;
                                    float f2 = 10000;
                                    if (((int) (f * f2)) == ((int) (f2 * fLJJJJLL))) {
                                        i12 = (int) (iIntValue2 * f);
                                        if (i12 <= iIntValue3) {
                                            i12 = iIntValue3;
                                        }
                                        i11 = iIntValue2;
                                    } else {
                                        i11 = (int) (iIntValue3 / f);
                                        scaleType = ImageView.ScaleType.FIT_CENTER;
                                        i12 = iIntValue3;
                                    }
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("resize height:");
                                    sb.append(iIntValue2);
                                    sb.append(" width:");
                                    sb.append(iIntValue3);
                                    sb.append(" imgHeight:");
                                    sb.append(iIntValue4);
                                    sb.append(" imgWidth:");
                                    sb.append(iIntValue5);
                                    sb.append(" imageHeight:");
                                    sb.append(i11);
                                    sb.append(" imageWidth:");
                                    sb.append(i12);
                                    sb.append(" scaleType:");
                                    sb.append(scaleType);
                                    CrashlyticsWrapper.logExcludePoorDevice(4, null, StringBuilderCache.release(sb));
                                    if (view3 instanceof ImageView) {
                                        ((ImageView) view3).setScaleType(scaleType);
                                    } else if (view3 instanceof InteractTagViewGroup) {
                                        ((InteractTagViewGroup) view3).setScaleType(scaleType);
                                    }
                                    ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
                                    layoutParams.width = i12;
                                    layoutParams.height = i11;
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, layoutParams);
                                } else {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("resize height:");
                                    sb2.append(iIntValue2);
                                    sb2.append(" width:");
                                    sb2.append(iIntValue3);
                                    sb2.append(" imgHeight:");
                                    sb2.append(iIntValue4);
                                    sb2.append(" imgWidth:");
                                    sb2.append(iIntValue5);
                                    CrashlyticsWrapper.logExcludePoorDevice(4, null, StringBuilderCache.release(sb2));
                                    ViewGroup.LayoutParams layoutParams2 = view3.getLayoutParams();
                                    layoutParams2.height = -1;
                                    layoutParams2.width = -1;
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, layoutParams2);
                                    if (view3 instanceof ImageView) {
                                        ((ImageView) view3).setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                                    } else if (view3 instanceof InteractTagViewGroup) {
                                        ((InteractTagViewGroup) view3).setScaleType(ImageView.ScaleType.FIT_CENTER);
                                    }
                                }
                                C1659560tB9.LIZLLL(smartImageView, aweme);
                            }
                        });
                        return;
                    }
                    return;
                }
                int screenWidth = UIUtils.getScreenWidth(smartImageView.getContext());
                ViewGroup.LayoutParams layoutParams = smartImageView.getLayoutParams();
                layoutParams.height = (int) ((screenWidth * (intRef.element * 1.0f)) / (intRef2.element * 1.0f));
                layoutParams.width = screenWidth;
                if (layoutParams instanceof FrameLayout.LayoutParams) {
                    ((FrameLayout.LayoutParams) layoutParams).gravity = 17;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, layoutParams);
                LIZLLL(smartImageView, aweme);
            }
        }
    }
}
