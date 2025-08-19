package X;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Network;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0HMM, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C0HMM {
    public final long LIZ;
    public C443940HMf LIZIZ;
    public final ArrayList<C0HMN> LIZJ;
    public final C0HMO LIZLLL;

    public abstract C443940HMf LIZ(Context context, Network network);

    public abstract String LIZJ();

    public C0HMM(C0HMO config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZLLL = config;
        this.LIZ = config.LIZIZ;
        this.LIZIZ = new C443940HMf("-11128");
        this.LIZJ = new ArrayList<>();
    }

    public final void LIZLLL(Context context) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sp_name_bd_convert_uid_");
        sb.append(0);
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(context, StringBuilderCache.release(sb), 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "context.getSharedPrefere…t\", Context.MODE_PRIVATE)");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(LIZJ());
        sb2.append("uid_time");
        long j = sharedPreferences.getLong(StringBuilderCache.release(sb2), 0L);
        if (j != 0 && System.currentTimeMillis() - j < this.LIZ) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(LIZJ());
            sb3.append("uid_carrier");
            String string = sharedPreferences.getString(StringBuilderCache.release(sb3), this.LIZIZ.LIZJ);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(LIZJ());
            sb4.append("uid_vendor");
            String string2 = sharedPreferences.getString(StringBuilderCache.release(sb4), this.LIZIZ.LIZLLL);
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(LIZJ());
            sb5.append("uid_errCode");
            String string3 = sharedPreferences.getString(StringBuilderCache.release(sb5), this.LIZIZ.LIZIZ);
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append(LIZJ());
            sb6.append("uid_token");
            String string4 = sharedPreferences.getString(StringBuilderCache.release(sb6), this.LIZIZ.LIZ);
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append(LIZJ());
            sb7.append("uid_province");
            String string5 = sharedPreferences.getString(StringBuilderCache.release(sb7), this.LIZIZ.LJFF);
            C443940HMf c443940HMf = this.LIZIZ;
            c443940HMf.LIZ = string4;
            c443940HMf.LIZIZ = string3;
            c443940HMf.LIZLLL = string2;
            c443940HMf.LIZJ = string;
            c443940HMf.LJ = 0;
            c443940HMf.LJFF = string5;
            c443940HMf.LJI = System.currentTimeMillis();
        }
    }

    public final C443940HMf LIZIZ(Context context, Network network) {
        C443940HMf c443940HMfLIZ = LIZ(context, network);
        Intrinsics.checkNotNullParameter(c443940HMfLIZ, "<set-?>");
        this.LIZIZ = c443940HMfLIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sp_name_bd_convert_uid_");
        sb.append(c443940HMfLIZ.LJ);
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(context, StringBuilderCache.release(sb), 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "context.getSharedPrefere…}\", Context.MODE_PRIVATE)");
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(LIZJ());
        sb2.append("uid_carrier");
        SharedPreferences.Editor editorPutString = editorEdit.putString(StringBuilderCache.release(sb2), c443940HMfLIZ.LIZJ);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(LIZJ());
        sb3.append("uid_vendor");
        SharedPreferences.Editor editorPutString2 = editorPutString.putString(StringBuilderCache.release(sb3), c443940HMfLIZ.LIZLLL);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(LIZJ());
        sb4.append("uid_errCode");
        SharedPreferences.Editor editorPutString3 = editorPutString2.putString(StringBuilderCache.release(sb4), c443940HMfLIZ.LIZIZ);
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append(LIZJ());
        sb5.append("uid_token");
        SharedPreferences.Editor editorPutString4 = editorPutString3.putString(StringBuilderCache.release(sb5), c443940HMfLIZ.LIZ);
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append(LIZJ());
        sb6.append("uid_province");
        SharedPreferences.Editor editorPutString5 = editorPutString4.putString(StringBuilderCache.release(sb6), c443940HMfLIZ.LJFF);
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append(LIZJ());
        sb7.append("uid_time");
        editorPutString5.putLong(StringBuilderCache.release(sb7), System.currentTimeMillis()).apply();
        Iterator<C0HMN> it = this.LIZJ.iterator();
        while (it.hasNext()) {
            C0HMN next = it.next();
            C443940HMf c443940HMf = this.LIZIZ;
            next.LIZ(c443940HMf, Intrinsics.areEqual(c443940HMf.LIZIZ, "01128"));
        }
        return c443940HMfLIZ;
    }
}
