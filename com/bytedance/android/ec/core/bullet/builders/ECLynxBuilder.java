package com.bytedance.android.ec.core.bullet.builders;

import X.C16N0;
import X.C16N1;
import android.content.Context;
import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.ec.core.bullet.widgets.ECBulletBaseDialog;
import com.bytedance.android.ec.core.bullet.widgets.ECBulletBottomDialog;
import com.bytedance.android.ec.core.bullet.widgets.ECBulletCenterDialog;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class ECLynxBuilder implements IECBulletDialogBuilder {
    public final Uri LIZ;
    public String LIZIZ;
    public String LIZJ;
    public boolean LIZLLL;
    public int LJ;
    public int LJFF;
    public final String LJI;
    public boolean LJII;
    public String LJIIIIZZ;
    public Context LJIIIZ;
    public String LJIIJ;

    @Override // com.bytedance.android.ec.core.bullet.builders.IECBulletDialogBuilder
    public final ECBulletBaseDialog build() throws NumberFormatException {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        String str = this.LIZJ;
        String str2 = null;
        if (Intrinsics.areEqual(str, "bottom")) {
            C16N1 c16n1 = ECBulletBottomDialog.Companion;
            Context context = this.LJIIIZ;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mContext");
                context = null;
            }
            FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            String queryParameter = this.LIZ.getQueryParameter("animation");
            if (queryParameter == null) {
                queryParameter = this.LJI;
            }
            String queryParameter2 = this.LIZ.getQueryParameter("height");
            if (queryParameter2 != null) {
                i5 = Integer.parseInt(queryParameter2);
            } else {
                i5 = this.LJ;
            }
            String queryParameter3 = this.LIZ.getQueryParameter("width");
            if (queryParameter3 != null) {
                i6 = Integer.parseInt(queryParameter3);
            } else {
                i6 = this.LJFF;
            }
            String queryParameter4 = this.LIZ.getQueryParameter("bg_color");
            if (queryParameter4 == null) {
                queryParameter4 = this.LIZIZ;
            }
            boolean booleanQueryParameter = this.LIZ.getBooleanQueryParameter("mask_clickable", this.LIZLLL);
            boolean booleanQueryParameter2 = this.LIZ.getBooleanQueryParameter("has_dim", this.LJII);
            String str3 = this.LJIIJ;
            if (str3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBid");
            } else {
                str2 = str3;
            }
            Uri uri = this.LIZ;
            String str4 = this.LJIIIIZZ;
            c16n1.getClass();
            return C16N1.LIZ(supportFragmentManager, queryParameter, i5, i6, queryParameter4, booleanQueryParameter, booleanQueryParameter2, str2, uri, str4);
        }
        if (Intrinsics.areEqual(str, "center")) {
            C16N0 c16n0 = ECBulletCenterDialog.Companion;
            Context context2 = this.LJIIIZ;
            if (context2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mContext");
                context2 = null;
            }
            FragmentManager supportFragmentManager2 = ((FragmentActivity) context2).getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager2, "getSupportFragmentManager(...)");
            String queryParameter5 = this.LIZ.getQueryParameter("animation");
            if (queryParameter5 == null) {
                queryParameter5 = this.LJI;
            }
            String queryParameter6 = this.LIZ.getQueryParameter("height");
            if (queryParameter6 != null) {
                i3 = Integer.parseInt(queryParameter6);
            } else {
                i3 = this.LJ;
            }
            String queryParameter7 = this.LIZ.getQueryParameter("width");
            if (queryParameter7 != null) {
                i4 = Integer.parseInt(queryParameter7);
            } else {
                i4 = this.LJFF;
            }
            String queryParameter8 = this.LIZ.getQueryParameter("bg_color");
            if (queryParameter8 == null) {
                queryParameter8 = this.LIZIZ;
            }
            boolean booleanQueryParameter3 = this.LIZ.getBooleanQueryParameter("mask_clickable", this.LIZLLL);
            boolean booleanQueryParameter4 = this.LIZ.getBooleanQueryParameter("has_dim", this.LJII);
            String str5 = this.LJIIJ;
            if (str5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBid");
            } else {
                str2 = str5;
            }
            Uri uri2 = this.LIZ;
            String str6 = this.LJIIIIZZ;
            c16n0.getClass();
            return C16N0.LIZ(supportFragmentManager2, queryParameter5, i3, i4, queryParameter8, booleanQueryParameter3, booleanQueryParameter4, str2, uri2, str6, false);
        }
        C16N0 c16n02 = ECBulletCenterDialog.Companion;
        Context context3 = this.LJIIIZ;
        if (context3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContext");
            context3 = null;
        }
        FragmentManager supportFragmentManager3 = ((FragmentActivity) context3).getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager3, "getSupportFragmentManager(...)");
        String queryParameter9 = this.LIZ.getQueryParameter("animation");
        if (queryParameter9 == null) {
            queryParameter9 = this.LJI;
        }
        String queryParameter10 = this.LIZ.getQueryParameter("height");
        if (queryParameter10 != null) {
            i = Integer.parseInt(queryParameter10);
        } else {
            i = this.LJ;
        }
        String queryParameter11 = this.LIZ.getQueryParameter("width");
        if (queryParameter11 != null) {
            i2 = Integer.parseInt(queryParameter11);
        } else {
            i2 = this.LJFF;
        }
        String queryParameter12 = this.LIZ.getQueryParameter("bg_color");
        if (queryParameter12 == null) {
            queryParameter12 = this.LIZIZ;
        }
        boolean booleanQueryParameter5 = this.LIZ.getBooleanQueryParameter("mask_clickable", this.LIZLLL);
        boolean booleanQueryParameter6 = this.LIZ.getBooleanQueryParameter("has_dim", this.LJII);
        String str7 = this.LJIIJ;
        if (str7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBid");
        } else {
            str2 = str7;
        }
        Uri uri3 = this.LIZ;
        String str8 = this.LJIIIIZZ;
        c16n02.getClass();
        return C16N0.LIZ(supportFragmentManager3, queryParameter9, i, i2, queryParameter12, booleanQueryParameter5, booleanQueryParameter6, str2, uri3, str8, true);
    }

    @Override // com.bytedance.android.ec.core.bullet.builders.IECBulletDialogBuilder
    public final IECBulletDialogBuilder setClickOutSide(boolean z) {
        this.LIZLLL = z;
        return this;
    }

    @Override // com.bytedance.android.ec.core.bullet.builders.IECBulletDialogBuilder
    public final IECBulletDialogBuilder setDinMount(boolean z) {
        this.LJII = z;
        return this;
    }

    @Override // com.bytedance.android.ec.core.bullet.builders.IECBulletDialogBuilder
    public final IECBulletDialogBuilder setHeight(int i) {
        this.LJ = i;
        return this;
    }

    @Override // com.bytedance.android.ec.core.bullet.builders.IECBulletDialogBuilder
    public final IECBulletDialogBuilder setInitData(String str) {
        this.LJIIIIZZ = str;
        return this;
    }

    @Override // com.bytedance.android.ec.core.bullet.builders.IECBulletDialogBuilder
    public final IECBulletDialogBuilder setWidth(int i) {
        this.LJFF = i;
        return this;
    }

    @Override // com.bytedance.android.ec.core.bullet.builders.IECBulletDialogBuilder
    public final IECBulletDialogBuilder setBgColor(String str) {
        if (str != null) {
            this.LIZIZ = str;
        }
        return this;
    }

    @Override // com.bytedance.android.ec.core.bullet.builders.IECBulletDialogBuilder
    public final IECBulletDialogBuilder setBid(String bid) {
        Intrinsics.checkNotNullParameter(bid, "bid");
        this.LJIIJ = bid;
        return this;
    }

    public IECBulletDialogBuilder setContext(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LJIIIZ = context;
        return this;
    }

    public ECLynxBuilder(Uri schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        this.LIZ = schema;
        this.LIZIZ = "#00ffffff";
        this.LIZJ = "bottom";
        this.LJI = "default";
    }

    @Override // com.bytedance.android.ec.core.bullet.builders.IECBulletDialogBuilder
    public final IECBulletDialogBuilder setGravity(String str) {
        if (str == null && (str = this.LIZ.getQueryParameter("gravity")) == null) {
            str = "bottom";
        }
        this.LIZJ = str;
        return this;
    }
}
