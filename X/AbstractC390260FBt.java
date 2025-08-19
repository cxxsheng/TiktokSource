package X;

import android.content.Context;
import android.graphics.Typeface;

/* renamed from: X.0FBt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public abstract class AbstractC390260FBt implements C0FC8 {
    public final int LIZ;
    public final InterfaceC390270FBu LIZIZ;
    public final C0FAV LIZJ;

    @Override // X.C0FC8
    public final int LIZIZ() {
        return this.LIZ;
    }

    public AbstractC390260FBt(C0FAV c0fav) {
        C390250FBs c390250FBs = new InterfaceC390270FBu() { // from class: X.0FBs
            @Override // X.InterfaceC390270FBu
            public final Object LIZIZ() {
                throw new UnsupportedOperationException("All preloaded fonts are blocking.");
            }

            @Override // X.InterfaceC390270FBu
            public final Typeface LIZ(Context context, AbstractC390260FBt abstractC390260FBt) {
                AbstractC390240FBr abstractC390240FBr;
                if (!(abstractC390260FBt instanceof AbstractC390240FBr) || (abstractC390240FBr = (AbstractC390240FBr) abstractC390260FBt) == null) {
                    return null;
                }
                if (!abstractC390240FBr.LJFF && abstractC390240FBr.LJI == null) {
                    abstractC390240FBr.LJI = abstractC390240FBr.LIZJ(context);
                }
                abstractC390240FBr.LJFF = true;
                return abstractC390240FBr.LJI;
            }
        };
        this.LIZ = 0;
        this.LIZIZ = c390250FBs;
        this.LIZJ = c0fav;
    }
}
