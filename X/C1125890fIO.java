package X;

import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.core.listener.ImageDisplayListener;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fIO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1125890fIO {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(View view, C1125770fIC c1125770fIC) {
        int iLIZJ;
        int iLIZIZ;
        int iLJ;
        if (view != null) {
            int iLIZ = 0;
            if (c1125770fIC != null) {
                iLIZJ = c1125770fIC.LIZJ();
                iLIZIZ = c1125770fIC.LIZIZ();
                iLJ = c1125770fIC.LJ();
                iLIZ = c1125770fIC.LIZ();
            } else {
                iLIZJ = 0;
                iLIZIZ = 0;
                iLJ = 0;
            }
            LIZ(view, iLIZIZ, iLIZJ, iLJ, iLIZ);
        }
    }

    public static void LIZJ(final RemoteImageView remoteImageView, String str) {
        if (remoteImageView == null) {
            return;
        }
        try {
            String string = remoteImageView.getTag().toString();
            if (!TextUtils.isEmpty(string)) {
                if (Intrinsics.areEqual(string, str)) {
                    return;
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.cam.coi.awa.uti.ViewUtils", "lopic", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (!TextUtils.isEmpty(str)) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) str);
            lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.FIT_XY);
            lightenImageRequestBuilderLoad.intoImageView(remoteImageView);
            lightenImageRequestBuilderLoad.display(new ImageDisplayListener() { // from class: X.0abZ
                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onIntermediateImageFailed(Uri uri, Throwable th2) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onIntermediateImageSet(Uri uri, ImageInfo imageInfo) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onRelease(Uri uri) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onStart(Uri uri, View view) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onFailed(Uri uri, View view, Throwable th2) {
                    try {
                        remoteImageView.setTag("");
                    } catch (Throwable th3) {
                        CatcherTrace.reportThrowable(th3, "c.s.a.u.cam.coi.awa.uti.ViewUtils$loadPic$1", "ofai", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }

                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                    try {
                        RemoteImageView remoteImageView2 = remoteImageView;
                        Comparable comparable = uri;
                        if (uri == null) {
                            comparable = "";
                        }
                        remoteImageView2.setTag(comparable);
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.s.a.u.cam.coi.awa.uti.ViewUtils$loadPic$1", "ocom10", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
            });
        }
    }

    public static void LIZ(View view, int i, int i2, int i3, int i4) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(view, "<this>");
        int iDp2px = UnitUtils.dp2px(i2);
        int iDp2px2 = UnitUtils.dp2px(i);
        int iDp2px3 = UnitUtils.dp2px(i3);
        int iDp2px4 = UnitUtils.dp2px(i4);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if ((layoutParams instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            if (marginLayoutParams.topMargin != iDp2px || marginLayoutParams.leftMargin != iDp2px2 || marginLayoutParams.width != iDp2px3 || marginLayoutParams.height != iDp2px4) {
                marginLayoutParams.topMargin = iDp2px;
                marginLayoutParams.leftMargin = iDp2px2;
                marginLayoutParams.width = iDp2px3;
                marginLayoutParams.height = iDp2px4;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
            }
        }
    }
}
