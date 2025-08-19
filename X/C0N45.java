package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.list.util.ECDensityUtil;
import com.bytedance.android.shopping.mall.homepage.card.flexible.cards.product.components.ProductStyle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.common.executors.CallerThreadExecutor;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.imagepipeline.core.ImagePipelineFactory;
import com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0N45, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0N45 {
    public static final ConcurrentHashMap<String, C0N3H> LIZ = new ConcurrentHashMap<>();
    public static final Set<String> LIZIZ = SetsKt__SetsKt.setOf((Object[]) new String[]{"douyin_number_abc_medium.otf", "douyin_number_abc_bold.otf", "douyin_number_abc_condensed_medium.otf", "douyin_number_abc_extra_bold.otf", "douyin_number_abc_extra_condensed_medium.otf"});

    public static Integer LJ(String str) {
        if (str == null) {
            return null;
        }
        try {
            if (StringsKt__StringsJVMKt.startsWith$default(str, "#", false, 2, null)) {
                return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
            }
            if (StringsKt__StringsJVMKt.startsWith$default(str, "rgba", false, 2, null)) {
                return Integer.valueOf(LIZJ(str));
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.ma.ho.car.pro14.mal3", "pacol", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return null;
        }
    }

    public static int LIZJ(String str) throws NumberFormatException {
        List listEmptyList;
        int i;
        boolean z;
        int i2;
        boolean z2;
        int i3;
        boolean z3;
        int i4;
        boolean z4;
        String strSubstring = str.substring(5, str.length() - 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        List<String> listSplit = new Regex(Constants.ACCEPT_TIME_SEPARATOR_SP).split(strSubstring, 0);
        if (!listSplit.isEmpty()) {
            ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
            while (listIterator.hasPrevious()) {
                if (listIterator.previous().length() != 0) {
                    listEmptyList = CollectionsKt___CollectionsKt.take(listSplit, listIterator.nextIndex() + 1);
                    break;
                }
            }
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        } else {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        String[] strArr = (String[]) listEmptyList.toArray(new String[0]);
        try {
            String str2 = strArr[0];
            int length = str2.length() - 1;
            int i5 = 0;
            boolean z5 = false;
            while (i5 <= length) {
                if (!z5) {
                    i4 = i5;
                } else {
                    i4 = length;
                }
                if (Intrinsics.compare((int) str2.charAt(i4), 32) <= 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (!z5) {
                    if (!z4) {
                        z5 = true;
                    } else {
                        i5++;
                    }
                } else {
                    if (!z4) {
                        break;
                    }
                    length--;
                }
            }
            int i6 = Integer.parseInt(str2.subSequence(i5, length + 1).toString());
            String str3 = strArr[1];
            int length2 = str3.length() - 1;
            int i7 = 0;
            boolean z6 = false;
            while (i7 <= length2) {
                if (!z6) {
                    i3 = i7;
                } else {
                    i3 = length2;
                }
                if (Intrinsics.compare((int) str3.charAt(i3), 32) <= 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (!z6) {
                    if (!z3) {
                        z6 = true;
                    } else {
                        i7++;
                    }
                } else {
                    if (!z3) {
                        break;
                    }
                    length2--;
                }
            }
            int i8 = Integer.parseInt(str3.subSequence(i7, length2 + 1).toString());
            String str4 = strArr[2];
            int length3 = str4.length() - 1;
            int i9 = 0;
            boolean z7 = false;
            while (i9 <= length3) {
                if (!z7) {
                    i2 = i9;
                } else {
                    i2 = length3;
                }
                if (Intrinsics.compare((int) str4.charAt(i2), 32) <= 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (!z7) {
                    if (!z2) {
                        z7 = true;
                    } else {
                        i9++;
                    }
                } else {
                    if (!z2) {
                        break;
                    }
                    length3--;
                }
            }
            int i10 = Integer.parseInt(str4.subSequence(i9, length3 + 1).toString());
            String str5 = strArr[3];
            int length4 = str5.length() - 1;
            int i11 = 0;
            boolean z8 = false;
            while (i11 <= length4) {
                if (!z8) {
                    i = i11;
                } else {
                    i = length4;
                }
                if (Intrinsics.compare((int) str5.charAt(i), 32) <= 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z8) {
                    if (!z) {
                        z8 = true;
                    } else {
                        i11++;
                    }
                } else {
                    if (!z) {
                        break;
                    }
                    length4--;
                }
            }
            float f = Float.parseFloat(str5.subSequence(i11, length4 + 1).toString());
            if (i6 >= 0 && i6 < 256 && i8 >= 0 && i8 < 256 && i10 >= 0 && i10 < 256 && 0.0f <= f && f <= 1.0f) {
                return Color.argb((int) (f * 255), i6, i8, i10);
            }
        } catch (NumberFormatException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.car.pro14.mal3", "gcolrg", "java/lang/NumberFormatException", ProfileManager.VERSION);
        }
        return 0;
    }

    public static int LJFF(Number number, Context context) {
        ECDensityUtil.INSTANCE.getClass();
        return ECDensityUtil.LIZJ(number, context, true);
    }

    public static int LIZIZ(Context context, Float f) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (f != null && f.floatValue() >= 0.0f) {
            ECDensityUtil.INSTANCE.getClass();
            return ECDensityUtil.LIZJ(f, context, true);
        }
        return 0;
    }

    public static float LIZLLL(int i, List list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        if (i >= list.size()) {
            return 0.0f;
        }
        return ((Number) list.get(i)).floatValue();
    }

    public static void LIZ(String url, final Function1 function1) {
        Intrinsics.checkNotNullParameter(url, "url");
        try {
            final DataSource<CloseableReference<CloseableImage>> dataSourceFetchDecodedImage = ImagePipelineFactory.getInstance().getImagePipeline().fetchDecodedImage(ImageRequestBuilder.newBuilderWithSource(Uri.parse(url)).build(), null);
            dataSourceFetchDecodedImage.subscribe(new BaseBitmapDataSubscriber() { // from class: X.0L3q
                public final void LIZ(Bitmap bitmap) {
                    Unit unit;
                    Function1<Bitmap, Unit> function12 = function1;
                    if (function12 == null) {
                        unit = null;
                    } else {
                        try {
                            function12.invoke(bitmap);
                            unit = Unit.INSTANCE;
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.sh.ma.ho.car.pro14.MallProductUtil$downloadImage$1$3$1", "ores", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                            return;
                        }
                    }
                    Result.m1866constructorimpl(unit);
                }

                @Override // com.facebook.datasource.BaseDataSubscriber
                public final void onFailureImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
                    try {
                        Boolean boolValueOf = null;
                        LIZ(null);
                        if (dataSource != null) {
                            boolValueOf = Boolean.valueOf(dataSource.close());
                        }
                        Result.m1866constructorimpl(boolValueOf);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.sh.ma.ho.car.pro14.MallProductUtil$downloadImage$1$3$1", "ofai1imp", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }

                @Override // com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber
                public final void onNewResultImpl(Bitmap bitmap) {
                    Object objValueOf;
                    DataSource<CloseableReference<CloseableImage>> dataSource = dataSourceFetchDecodedImage;
                    try {
                        if (!dataSource.isFinished() || bitmap == null) {
                            LIZ(null);
                            objValueOf = Unit.INSTANCE;
                        } else {
                            LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap));
                            objValueOf = Boolean.valueOf(dataSource.close());
                        }
                        Result.m1866constructorimpl(objValueOf);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.sh.ma.ho.car.pro14.MallProductUtil$downloadImage$1$3$1", "oneresimp", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
            }, CallerThreadExecutor.getInstance());
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.ma.ho.car.pro14.mal3", "dowim", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static void LJII(View view, ProductStyle productStyle) {
        int iLJFF;
        int iLJFF2;
        int iLJFF3;
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (productStyle == null) {
            return;
        }
        Float paddingLeft = productStyle.getPaddingLeft();
        int iLJFF4 = 0;
        if (paddingLeft != null) {
            iLJFF = LJFF(paddingLeft, view.getContext());
        } else {
            iLJFF = 0;
        }
        Float paddingTop = productStyle.getPaddingTop();
        if (paddingTop != null) {
            iLJFF2 = LJFF(paddingTop, view.getContext());
        } else {
            iLJFF2 = 0;
        }
        Float paddingRight = productStyle.getPaddingRight();
        if (paddingRight != null) {
            iLJFF3 = LJFF(paddingRight, view.getContext());
        } else {
            iLJFF3 = 0;
        }
        Float paddingBottom = productStyle.getPaddingBottom();
        if (paddingBottom != null) {
            iLJFF4 = LJFF(paddingBottom, view.getContext());
        }
        view.setPadding(iLJFF, iLJFF2, iLJFF3, iLJFF4);
    }

    public static void LJI(ViewGroup.LayoutParams layoutParams, ProductStyle productStyle, Context context) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int iLJFF;
        int iLJFF2;
        int iLJFF3;
        Intrinsics.checkNotNullParameter(layoutParams, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        if (productStyle != null && (layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            Float marginLeft = productStyle.getMarginLeft();
            int iLJFF4 = 0;
            if (marginLeft != null) {
                iLJFF = LJFF(marginLeft, context);
            } else {
                iLJFF = 0;
            }
            Float marginTop = productStyle.getMarginTop();
            if (marginTop != null) {
                iLJFF2 = LJFF(marginTop, context);
            } else {
                iLJFF2 = 0;
            }
            Float marginRight = productStyle.getMarginRight();
            if (marginRight != null) {
                iLJFF3 = LJFF(marginRight, context);
            } else {
                iLJFF3 = 0;
            }
            Float marginBottom = productStyle.getMarginBottom();
            if (marginBottom != null) {
                iLJFF4 = LJFF(marginBottom, context);
            }
            marginLayoutParams.setMargins(iLJFF, iLJFF2, iLJFF3, iLJFF4);
        }
    }
}
