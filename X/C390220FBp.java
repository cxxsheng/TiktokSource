package X;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import android.os.ParcelFileDescriptor;
import java.io.File;
import java.util.ArrayList;

/* renamed from: X.0FBp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C390220FBp {
    public static final C390220FBp LIZ = new C390220FBp();

    public static FontVariationAxis[] LIZLLL(C0FAV c0fav, Context context) {
        if (context != null) {
            C389460F8r.LIZ(context);
        } else if (c0fav.LIZIZ) {
            throw new IllegalStateException("Required density, but not provided");
        }
        ArrayList arrayList = (ArrayList) c0fav.LIZ;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            C0FAZ c0faz = (C0FAZ) arrayList.get(i);
            arrayList2.add(new FontVariationAxis(c0faz.LIZJ(), c0faz.LIZ()));
        }
        return (FontVariationAxis[]) arrayList2.toArray(new FontVariationAxis[0]);
    }

    public final Typeface LIZIZ(File file, Context context, C0FAV c0fav) {
        if (context == null) {
            return null;
        }
        return new Typeface.Builder(file).setFontVariationSettings(LIZLLL(c0fav, context)).build();
    }

    public final Typeface LIZJ(ParcelFileDescriptor parcelFileDescriptor, Context context, C0FAV c0fav) {
        if (context == null) {
            return null;
        }
        return new Typeface.Builder(parcelFileDescriptor.getFileDescriptor()).setFontVariationSettings(LIZLLL(c0fav, context)).build();
    }

    public final Typeface LIZ(AssetManager assetManager, String str, Context context, C0FAV c0fav) {
        if (context == null) {
            return null;
        }
        return new Typeface.Builder(assetManager, str).setFontVariationSettings(LIZLLL(c0fav, context)).build();
    }
}
