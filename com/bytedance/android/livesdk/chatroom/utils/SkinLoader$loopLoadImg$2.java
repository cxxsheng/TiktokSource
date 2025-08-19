package com.bytedance.android.livesdk.chatroom.utils;

import X.C07BE;
import X.C07BH;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import kotlin.jvm.internal.ALambdaS180S1100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class SkinLoader$loopLoadImg$2 implements C07BH {
    public final /* synthetic */ C07BH LIZ;
    public final /* synthetic */ int LIZIZ;
    public final /* synthetic */ SkinLoader LIZJ;
    public final /* synthetic */ ArrayList<C07BE> LIZLLL;
    public final /* synthetic */ View LJ;

    @Override // X.C07BH
    public final void LIZ(Disposable disposable) {
    }

    @Override // X.C07BH
    public final void LIZIZ(SkinLoadResultType result, String str) {
        Intrinsics.checkNotNullParameter(result, "result");
        new ALambdaS180S1100000_3(result, str, 3);
        SkinLoadResultType skinLoadResultType = SkinLoadResultType.ERROR;
        if (result == skinLoadResultType) {
            C07BH c07bh = this.LIZ;
            if (c07bh != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LIZIZ);
                sb.append(" img is error.");
                c07bh.LIZIZ(skinLoadResultType, StringBuilderCache.release(sb));
            }
            this.LIZJ.LIZLLL(this.LIZLLL, this.LIZIZ + 1, this.LJ, this);
            return;
        }
        C07BH c07bh2 = this.LIZ;
        if (c07bh2 != null) {
            c07bh2.LIZIZ(result, str);
        }
    }

    public SkinLoader$loopLoadImg$2(C07BH c07bh, int i, SkinLoader skinLoader, ArrayList<C07BE> arrayList, View view) {
        this.LIZ = c07bh;
        this.LIZIZ = i;
        this.LIZJ = skinLoader;
        this.LIZLLL = arrayList;
        this.LJ = view;
    }
}
