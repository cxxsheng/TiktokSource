package X;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;

/* renamed from: X.0IAw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C466470IAw extends C0IB3<SharedPreferences> {
    public final /* synthetic */ AbstractC466450IAu LIZIZ;

    public C466470IAw(AbstractC466450IAu abstractC466450IAu) {
        this.LIZIZ = abstractC466450IAu;
    }

    public final Object LIZ(String str, Object[] objArr) {
        AbstractC466450IAu abstractC466450IAu = this.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C466460IAv.LIZIZ(abstractC466450IAu, "ug_install_settings_pref"));
        sb.append("_");
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("ug_install_settings_pref_");
        sb2.append(str);
        if (TextUtils.equals(strRelease, StringBuilderCache.release(sb2))) {
            Context context = (Context) objArr[0];
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("ug_install_settings_pref_");
            sb3.append(str);
            return KevaSpAopHook.getSharedPreferences(context, StringBuilderCache.release(sb3), 0);
        }
        return KevaSpAopHook.getSharedPreferences((Context) objArr[0], strRelease, 0);
    }
}
