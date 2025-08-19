package com.bytedance.android.ad.sdk.model;

import android.graphics.Bitmap;
import android.net.Uri;
import java.io.File;

/* loaded from: classes40.dex */
public final class AdImageParams {
    public String LIZ;
    public Uri LIZIZ;
    public File LIZJ;
    public int LIZLLL;
    public int LJ;
    public String LJFF;
    public int LJI;
    public boolean LJII;
    public int LJIIIIZZ;
    public Bitmap.Config LJIIIZ;

    public AdImageParams() {
        this.LJI = 1;
        this.LJII = true;
        this.LJIIIZ = Bitmap.Config.ARGB_8888;
    }

    public AdImageParams(String str) {
        this();
        this.LIZ = str;
    }

    public AdImageParams(String str, int i, int i2) {
        this(str);
        this.LIZLLL = i;
        this.LJ = i2;
    }
}
