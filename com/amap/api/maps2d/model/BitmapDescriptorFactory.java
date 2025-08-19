package com.amap.api.maps2d.model;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.amap.api.mapcore2d.ai;
import com.amap.api.mapcore2d.ar;
import com.amap.api.mapcore2d.cm;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.FileInputStream;

/* loaded from: classes41.dex */
public final class BitmapDescriptorFactory {
    public static BitmapDescriptor defaultMarker() {
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(ai.a.marker_default2d.name());
            sb.append(".png");
            return fromAsset(StringBuilderCache.release(sb));
        } catch (Throwable th) {
            cm.a(th, "BitmapDescriptorFactory", "defaultMarker");
            return null;
        }
    }

    public static BitmapDescriptor fromAsset(String str) {
        try {
            return fromBitmap(cm.a(str));
        } catch (Throwable th) {
            cm.a(th, "BitmapDescriptorFactory", "fromAsset");
            return null;
        }
    }

    public static BitmapDescriptor fromBitmap(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        try {
            return new BitmapDescriptor(bitmap);
        } catch (Throwable th) {
            cm.a(th, "BitmapDescriptorFactory", "fromBitmap");
            return null;
        }
    }

    public static BitmapDescriptor fromFile(String str) {
        try {
            Context context = ar.a;
            if (context == null) {
                return null;
            }
            FileInputStream fileInputStreamOpenFileInput = context.openFileInput(str);
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(fileInputStreamOpenFileInput);
            fileInputStreamOpenFileInput.close();
            return fromBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream);
        } catch (Throwable th) {
            cm.a(th, "BitmapDescriptorFactory", "fromFile");
            return null;
        }
    }

    public static BitmapDescriptor fromPath(String str) {
        try {
            return fromBitmap(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(str));
        } catch (Throwable th) {
            cm.a(th, "BitmapDescriptorFactory", "fromPath");
            return null;
        }
    }

    public static BitmapDescriptor fromResource(int i) {
        try {
            Context context = ar.a;
            if (context == null) {
                return null;
            }
            return fromBitmap(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(context.getResources().openRawResource(i)));
        } catch (Throwable th) {
            cm.a(th, "BitmapDescriptorFactory", "fromResource");
            return null;
        }
    }

    public static Bitmap a(View view) {
        try {
            view.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
            view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
            view.buildDrawingCache();
            return view.getDrawingCache().copy(Bitmap.Config.ARGB_8888, false);
        } catch (Throwable th) {
            cm.a(th, "BitmapDescriptorFactory", "getViewBitmap");
            return null;
        }
    }

    public static BitmapDescriptor fromView(View view) {
        try {
            Context context = ar.a;
            if (context == null) {
                return null;
            }
            FrameLayout frameLayout = new FrameLayout(context);
            frameLayout.addView(view);
            frameLayout.destroyDrawingCache();
            return fromBitmap(a(frameLayout));
        } catch (Throwable th) {
            cm.a(th, "BitmapDescriptorFactory", "fromView");
            return null;
        }
    }

    public static BitmapDescriptor defaultMarker(float f) {
        try {
            float f2 = (((int) (f + 15.0f)) / 30) * 30;
            if (f2 > 330.0f) {
                f2 = 330.0f;
            } else if (f2 < 0.0f) {
                f2 = 0.0f;
            }
            String str = "";
            if (f2 == 0.0f) {
                str = "RED";
            } else if (f2 == 30.0f) {
                str = "ORANGE";
            } else if (f2 == 60.0f) {
                str = "YELLOW";
            } else if (f2 == 120.0f) {
                str = "GREEN";
            } else if (f2 == 180.0f) {
                str = "CYAN";
            } else if (f2 == 210.0f) {
                str = "AZURE";
            } else if (f2 == 240.0f) {
                str = "BLUE";
            } else if (f2 == 270.0f) {
                str = "VIOLET";
            } else if (f2 == 300.0f) {
                str = "MAGENTAV";
            } else if (f2 == 330.0f) {
                str = "ROSE";
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append("2d.png");
            return fromAsset(StringBuilderCache.release(sb));
        } catch (Throwable th) {
            cm.a(th, "BitmapDescriptorFactory", "defaultMarker");
            return null;
        }
    }
}
