package androidx.core.graphics.drawable;

import X.C1789220wYH;
import X.C1789700wZ3;
import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.view.ViewCompat;
import androidx.versionedparcelable.CustomVersionedParcelable;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.nio.charset.Charset;

/* loaded from: classes30.dex */
public class IconCompat extends CustomVersionedParcelable {
    public static final PorterDuff.Mode DEFAULT_TINT_MODE = PorterDuff.Mode.SRC_IN;
    public byte[] mData;
    public int mInt1;
    public int mInt2;
    public Object mObj1;
    public Parcelable mParcelable;
    public String mString1;
    public ColorStateList mTintList;
    public PorterDuff.Mode mTintMode;
    public String mTintModeStr;
    public int mType;

    public static String typeToString(int i) {
        switch (i) {
            case 1:
                return "BITMAP";
            case 2:
                return "RESOURCE";
            case 3:
                return "DATA";
            case 4:
                return "URI";
            case 5:
                return "BITMAP_MASKABLE";
            case 6:
                return "URI_MASKABLE";
            default:
                return "UNKNOWN";
        }
    }

    public IconCompat() {
        this.mType = -1;
        this.mTintMode = DEFAULT_TINT_MODE;
    }

    public int getType() {
        int i = this.mType;
        if (i == -1) {
            return C1789700wZ3.LIZLLL(this.mObj1);
        }
        return i;
    }

    public Icon toIcon() {
        return toIcon(null);
    }

    public Bitmap getBitmap() {
        int i = this.mType;
        if (i == -1) {
            Object obj = this.mObj1;
            if (obj instanceof Bitmap) {
                return (Bitmap) obj;
            }
            return null;
        }
        if (i == 1) {
            return (Bitmap) this.mObj1;
        }
        if (i == 5) {
            return createLegacyIconFromAdaptiveIcon((Bitmap) this.mObj1, true);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("called getBitmap() on ");
        sb.append(this);
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    public int getResId() {
        int i = this.mType;
        if (i == -1) {
            return C1789700wZ3.LIZIZ(this.mObj1);
        }
        if (i == 2) {
            return this.mInt1;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("called getResId() on ");
        sb.append(this);
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    public String getResPackage() {
        int i = this.mType;
        if (i == -1) {
            return C1789700wZ3.LIZJ(this.mObj1);
        }
        if (i == 2) {
            String str = this.mString1;
            if (str != null && !TextUtils.isEmpty(str)) {
                return this.mString1;
            }
            return ((String) this.mObj1).split(Constants.COLON_SEPARATOR, -1)[0];
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("called getResPackage() on ");
        sb.append(this);
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    public Uri getUri() {
        int i = this.mType;
        if (i == -1) {
            return C1789700wZ3.LJ(this.mObj1);
        }
        if (i != 4 && i != 6) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("called getUri() on ");
            sb.append(this);
            throw new IllegalStateException(StringBuilderCache.release(sb));
        }
        return Uri.parse((String) this.mObj1);
    }

    @Override // androidx.versionedparcelable.CustomVersionedParcelable
    public void onPostParceling() {
        this.mTintMode = PorterDuff.Mode.valueOf(this.mTintModeStr);
        switch (this.mType) {
            case -1:
                Parcelable parcelable = this.mParcelable;
                if (parcelable != null) {
                    this.mObj1 = parcelable;
                    return;
                }
                throw new IllegalArgumentException("Invalid icon");
            case 0:
            default:
                return;
            case 1:
            case 5:
                Parcelable parcelable2 = this.mParcelable;
                if (parcelable2 != null) {
                    this.mObj1 = parcelable2;
                    return;
                }
                byte[] bArr = this.mData;
                this.mObj1 = bArr;
                this.mType = 3;
                this.mInt1 = 0;
                this.mInt2 = bArr.length;
                return;
            case 2:
            case 4:
            case 6:
                String str = new String(this.mData, Charset.forName("UTF-16"));
                this.mObj1 = str;
                if (this.mType != 2 || this.mString1 != null) {
                    return;
                }
                this.mString1 = str.split(Constants.COLON_SEPARATOR, -1)[0];
                return;
            case 3:
                this.mObj1 = this.mData;
                return;
        }
    }

    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        switch (this.mType) {
            case -1:
                bundle.putParcelable("obj", (Parcelable) this.mObj1);
                break;
            case 0:
            default:
                throw new IllegalArgumentException("Invalid icon");
            case 1:
            case 5:
                bundle.putParcelable("obj", (Bitmap) this.mObj1);
                break;
            case 2:
            case 4:
            case 6:
                bundle.putString("obj", (String) this.mObj1);
                break;
            case 3:
                bundle.putByteArray("obj", (byte[]) this.mObj1);
                break;
        }
        bundle.putInt("type", this.mType);
        bundle.putInt("int1", this.mInt1);
        bundle.putInt("int2", this.mInt2);
        bundle.putString("string1", this.mString1);
        ColorStateList colorStateList = this.mTintList;
        if (colorStateList != null) {
            bundle.putParcelable("tint_list", colorStateList);
        }
        PorterDuff.Mode mode = this.mTintMode;
        if (mode != DEFAULT_TINT_MODE) {
            bundle.putString("tint_mode", mode.name());
        }
        return bundle;
    }

    public String toString() {
        if (this.mType == -1) {
            return String.valueOf(this.mObj1);
        }
        StringBuilder sb = new StringBuilder("Icon(typ=");
        sb.append(typeToString(this.mType));
        switch (this.mType) {
            case 1:
            case 5:
                sb.append(" size=");
                sb.append(((Bitmap) this.mObj1).getWidth());
                sb.append("x");
                sb.append(((Bitmap) this.mObj1).getHeight());
                break;
            case 2:
                sb.append(" pkg=");
                sb.append(this.mString1);
                sb.append(" id=");
                sb.append(String.format("0x%08x", Integer.valueOf(getResId())));
                break;
            case 3:
                sb.append(" len=");
                sb.append(this.mInt1);
                if (this.mInt2 != 0) {
                    sb.append(" off=");
                    sb.append(this.mInt2);
                    break;
                }
                break;
            case 4:
            case 6:
                sb.append(" uri=");
                sb.append(this.mObj1);
                break;
        }
        if (this.mTintList != null) {
            sb.append(" tint=");
            sb.append(this.mTintList);
        }
        if (this.mTintMode != DEFAULT_TINT_MODE) {
            sb.append(" mode=");
            sb.append(this.mTintMode);
        }
        sb.append(")");
        return sb.toString();
    }

    public IconCompat setTintList(ColorStateList colorStateList) {
        this.mTintList = colorStateList;
        return this;
    }

    public IconCompat setTintMode(PorterDuff.Mode mode) {
        this.mTintMode = mode;
        return this;
    }

    public static IconCompat createFromIcon(Icon icon) {
        return C1789700wZ3.LIZ(icon);
    }

    public Icon toIcon(Context context) {
        return C1789700wZ3.LJI(this, context);
    }

    public static IconCompat createWithAdaptiveBitmap(Bitmap bitmap) {
        bitmap.getClass();
        IconCompat iconCompat = new IconCompat(5);
        iconCompat.mObj1 = bitmap;
        return iconCompat;
    }

    public static IconCompat createWithAdaptiveBitmapContentUri(Uri uri) {
        uri.getClass();
        return createWithAdaptiveBitmapContentUri(uri.toString());
    }

    public static IconCompat createWithBitmap(Bitmap bitmap) {
        bitmap.getClass();
        IconCompat iconCompat = new IconCompat(1);
        iconCompat.mObj1 = bitmap;
        return iconCompat;
    }

    public static IconCompat createWithContentUri(Uri uri) {
        uri.getClass();
        return createWithContentUri(uri.toString());
    }

    public Drawable loadDrawable(Context context) {
        checkResource(context);
        return C1789700wZ3.LJFF(toIcon(context), context);
    }

    public IconCompat setTint(int i) {
        setTintList(ColorStateList.valueOf(i));
        return this;
    }

    public IconCompat(int i) {
        this.mTintMode = DEFAULT_TINT_MODE;
        this.mType = i;
    }

    public static IconCompat createFromIconOrNullIfZeroResId(Icon icon) {
        if (C1789700wZ3.LIZLLL(icon) == 2 && C1789700wZ3.LIZIZ(icon) == 0) {
            return null;
        }
        return C1789700wZ3.LIZ(icon);
    }

    public static IconCompat createWithAdaptiveBitmapContentUri(String str) {
        str.getClass();
        IconCompat iconCompat = new IconCompat(6);
        iconCompat.mObj1 = str;
        return iconCompat;
    }

    public static IconCompat createWithContentUri(String str) {
        str.getClass();
        IconCompat iconCompat = new IconCompat(4);
        iconCompat.mObj1 = str;
        return iconCompat;
    }

    public InputStream getUriInputStream(Context context) {
        Uri uri = getUri();
        String scheme = uri.getScheme();
        if (!MiPushMessage.KEY_CONTENT.equals(scheme) && !"file".equals(scheme)) {
            try {
                return new FileInputStream(new File((String) this.mObj1));
            } catch (FileNotFoundException | Exception unused) {
                return null;
            }
        }
        return context.getContentResolver().openInputStream(uri);
    }

    public static IconCompat createFromBundle(Bundle bundle) {
        int i = bundle.getInt("type");
        IconCompat iconCompat = new IconCompat(i);
        iconCompat.mInt1 = bundle.getInt("int1");
        iconCompat.mInt2 = bundle.getInt("int2");
        iconCompat.mString1 = bundle.getString("string1");
        if (bundle.containsKey("tint_list")) {
            iconCompat.mTintList = (ColorStateList) bundle.getParcelable("tint_list");
        }
        if (bundle.containsKey("tint_mode")) {
            iconCompat.mTintMode = PorterDuff.Mode.valueOf(bundle.getString("tint_mode"));
        }
        switch (i) {
            case -1:
            case 1:
            case 5:
                iconCompat.mObj1 = bundle.getParcelable("obj");
                break;
            case 2:
            case 4:
            case 6:
                iconCompat.mObj1 = bundle.getString("obj");
                break;
            case 3:
                iconCompat.mObj1 = bundle.getByteArray("obj");
                break;
        }
        return iconCompat;
    }

    public void checkResource(Context context) {
        Object obj;
        int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier;
        if (this.mType == 2 && (obj = this.mObj1) != null) {
            String str = (String) obj;
            if (!str.contains(Constants.COLON_SEPARATOR)) {
                return;
            }
            String str2 = str.split(Constants.COLON_SEPARATOR, -1)[1];
            String str3 = str2.split("/", -1)[0];
            String str4 = str2.split("/", -1)[1];
            String str5 = str.split(Constants.COLON_SEPARATOR, -1)[0];
            if (!"0_resource_name_obfuscated".equals(str4) && this.mInt1 != (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(getResources(context, getResPackage()), str4, str3, str5))) {
                this.mInt1 = iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier;
            }
        }
    }

    @Override // androidx.versionedparcelable.CustomVersionedParcelable
    public void onPreParceling(boolean z) {
        this.mTintModeStr = this.mTintMode.name();
        switch (this.mType) {
            case -1:
                if (!z) {
                    this.mParcelable = (Parcelable) this.mObj1;
                    return;
                }
                throw new IllegalArgumentException("Can't serialize Icon created with IconCompat#createFromIcon");
            case 0:
            default:
                return;
            case 1:
            case 5:
                if (z) {
                    Bitmap bitmap = (Bitmap) this.mObj1;
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    bitmap.compress(Bitmap.CompressFormat.PNG, 90, byteArrayOutputStream);
                    this.mData = byteArrayOutputStream.toByteArray();
                    return;
                }
                this.mParcelable = (Parcelable) this.mObj1;
                return;
            case 2:
                this.mData = ((String) this.mObj1).getBytes(Charset.forName("UTF-16"));
                return;
            case 3:
                this.mData = (byte[]) this.mObj1;
                return;
            case 4:
            case 6:
                this.mData = this.mObj1.toString().getBytes(Charset.forName("UTF-16"));
                return;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private Drawable loadDrawableInner(Context context) {
        switch (this.mType) {
            case 1:
                return new BitmapDrawable(context.getResources(), (Bitmap) this.mObj1);
            case 2:
                String resPackage = getResPackage();
                if (TextUtils.isEmpty(resPackage)) {
                    resPackage = context.getPackageName();
                }
                try {
                    return ResourcesCompat.getDrawable(getResources(context, resPackage), this.mInt1, context.getTheme());
                } catch (RuntimeException unused) {
                    break;
                }
            case 3:
                return new BitmapDrawable(context.getResources(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray((byte[]) this.mObj1, this.mInt1, this.mInt2));
            case 4:
                InputStream uriInputStream = getUriInputStream(context);
                if (uriInputStream != null) {
                    return new BitmapDrawable(context.getResources(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(uriInputStream));
                }
                return null;
            case 5:
                return new BitmapDrawable(context.getResources(), createLegacyIconFromAdaptiveIcon((Bitmap) this.mObj1, false));
            case 6:
                InputStream uriInputStream2 = getUriInputStream(context);
                if (uriInputStream2 != null) {
                    if (Build.VERSION.SDK_INT >= 26) {
                        return C1789220wYH.LIZ(null, new BitmapDrawable(context.getResources(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(uriInputStream2)));
                    }
                    return new BitmapDrawable(context.getResources(), createLegacyIconFromAdaptiveIcon(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(uriInputStream2), false));
                }
                return null;
            default:
                return null;
        }
    }

    public static IconCompat createWithResource(Context context, int i) {
        context.getClass();
        return createWithResource(context.getResources(), context.getPackageName(), i);
    }

    public static Resources getResources(Context context, String str) {
        if ("android".equals(str)) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem();
        }
        PackageManager packageManager = context.getPackageManager();
        try {
            ApplicationInfo applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo(packageManager, str, 8192);
            if (applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo != null) {
                return packageManager.getResourcesForApplication(applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo);
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return null;
    }

    public static IconCompat createFromIcon(Context context, Icon icon) {
        icon.getClass();
        int iLIZLLL = C1789700wZ3.LIZLLL(icon);
        if (iLIZLLL != 2) {
            if (iLIZLLL != 4) {
                if (iLIZLLL != 6) {
                    IconCompat iconCompat = new IconCompat(-1);
                    iconCompat.mObj1 = icon;
                    return iconCompat;
                }
                return createWithAdaptiveBitmapContentUri(C1789700wZ3.LJ(icon));
            }
            return createWithContentUri(C1789700wZ3.LJ(icon));
        }
        String strLIZJ = C1789700wZ3.LIZJ(icon);
        try {
            return createWithResource(getResources(context, strLIZJ), strLIZJ, C1789700wZ3.LIZIZ(icon));
        } catch (Resources.NotFoundException unused) {
            throw new IllegalArgumentException("Icon resource cannot be found");
        }
    }

    public static Bitmap createLegacyIconFromAdaptiveIcon(Bitmap bitmap, boolean z) {
        int iMin = (int) (Math.min(bitmap.getWidth(), bitmap.getHeight()) * 0.6666667f);
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(iMin, iMin, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        Paint paint = new Paint(3);
        float f = iMin;
        float f2 = 0.5f * f;
        float f3 = 0.9166667f * f2;
        if (z) {
            float f4 = 0.010416667f * f;
            paint.setColor(0);
            paint.setShadowLayer(f4, 0.0f, f * 0.020833334f, 1023410176);
            canvas.drawCircle(f2, f2, f3, paint);
            paint.setShadowLayer(f4, 0.0f, 0.0f, 503316480);
            canvas.drawCircle(f2, f2, f3, paint);
            paint.clearShadowLayer();
        }
        paint.setColor(ViewCompat.MEASURED_STATE_MASK);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        Matrix matrix = new Matrix();
        matrix.setTranslate((-(bitmap.getWidth() - iMin)) / 2.0f, (-(bitmap.getHeight() - iMin)) / 2.0f);
        bitmapShader.setLocalMatrix(matrix);
        paint.setShader(bitmapShader);
        canvas.drawCircle(f2, f2, f3, paint);
        canvas.setBitmap(null);
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }

    public static IconCompat createWithData(byte[] bArr, int i, int i2) {
        bArr.getClass();
        IconCompat iconCompat = new IconCompat(3);
        iconCompat.mObj1 = bArr;
        iconCompat.mInt1 = i;
        iconCompat.mInt2 = i2;
        return iconCompat;
    }

    public static IconCompat createWithResource(Resources resources, String str, int i) {
        str.getClass();
        if (i != 0) {
            IconCompat iconCompat = new IconCompat(2);
            iconCompat.mInt1 = i;
            if (resources != null) {
                try {
                    iconCompat.mObj1 = resources.getResourceName(i);
                } catch (Resources.NotFoundException unused) {
                    throw new IllegalArgumentException("Icon resource cannot be found");
                }
            } else {
                iconCompat.mObj1 = str;
            }
            iconCompat.mString1 = str;
            return iconCompat;
        }
        throw new IllegalArgumentException("Drawable resource ID must not be 0");
    }

    public void addToShortcutIntent(Intent intent, Drawable drawable, Context context) throws PackageManager.NameNotFoundException {
        Bitmap bitmapCopy;
        checkResource(context);
        int i = this.mType;
        if (i != 1) {
            if (i != 2) {
                if (i == 5) {
                    bitmapCopy = createLegacyIconFromAdaptiveIcon((Bitmap) this.mObj1, true);
                    if (drawable != null) {
                    }
                } else {
                    throw new IllegalArgumentException("Icon type not supported for intent shortcuts");
                }
            } else {
                try {
                    Context contextCreatePackageContext = context.createPackageContext(getResPackage(), 0);
                    if (drawable == null) {
                        intent.putExtra("android.intent.extra.shortcut.ICON_RESOURCE", Intent.ShortcutIconResource.fromContext(contextCreatePackageContext, this.mInt1));
                        return;
                    }
                    Drawable drawable2 = ContextCompat.getDrawable(contextCreatePackageContext, this.mInt1);
                    if (drawable2.getIntrinsicWidth() > 0 && drawable2.getIntrinsicHeight() > 0) {
                        bitmapCopy = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(drawable2.getIntrinsicWidth(), drawable2.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
                    } else {
                        int launcherLargeIconSize = ((ActivityManager) contextCreatePackageContext.getSystemService("activity")).getLauncherLargeIconSize();
                        bitmapCopy = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(launcherLargeIconSize, launcherLargeIconSize, Bitmap.Config.ARGB_8888);
                    }
                    drawable2.setBounds(0, 0, bitmapCopy.getWidth(), bitmapCopy.getHeight());
                    drawable2.draw(new Canvas(bitmapCopy));
                } catch (PackageManager.NameNotFoundException e) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Can't find package ");
                    sb.append(this.mObj1);
                    throw new IllegalArgumentException(StringBuilderCache.release(sb), e);
                }
            }
            int width = bitmapCopy.getWidth();
            int height = bitmapCopy.getHeight();
            drawable.setBounds(width / 2, height / 2, width, height);
            drawable.draw(new Canvas(bitmapCopy));
        } else {
            bitmapCopy = (Bitmap) this.mObj1;
            if (drawable != null) {
                bitmapCopy = bitmapCopy.copy(bitmapCopy.getConfig(), true);
                int width2 = bitmapCopy.getWidth();
                int height2 = bitmapCopy.getHeight();
                drawable.setBounds(width2 / 2, height2 / 2, width2, height2);
                drawable.draw(new Canvas(bitmapCopy));
            }
        }
        intent.putExtra("android.intent.extra.shortcut.ICON", bitmapCopy);
    }
}
