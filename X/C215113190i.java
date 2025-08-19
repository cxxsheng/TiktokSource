package X;

import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Iterator;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.190i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C215113190i extends C877570YOa {
    public boolean LJ;
    public InterfaceC215114190j LJFF;
    public ViewGroup LJI;

    @Override // X.C877570YOa
    public final void LJIJI() {
        InterfaceC215114190j interfaceC215114190j = this.LJFF;
        if (interfaceC215114190j != null) {
            interfaceC215114190j.onUnBind();
        }
        this.LJFF = null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C215113190i(C0YOX searchAdElementParam) {
        super(searchAdElementParam);
        Intrinsics.checkNotNullParameter(searchAdElementParam, "searchAdElementParam");
    }

    @Override // X.C877570YOa, X.InterfaceC867880XuR
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        InterfaceC215114190j interfaceC215114190j = this.LJFF;
        if (interfaceC215114190j != null) {
            interfaceC215114190j.be();
        }
    }

    public final String LJIJJ(String str) {
        try {
            JSONObject searchParams = this.LIZ.LIZLLL.getSearchParams();
            if (searchParams != null) {
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(str).put("search_params", searchParams));
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
            }
            Result.m1866constructorimpl(null);
            return str;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.sea.man1.sea60", "apseap", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return str;
        }
    }

    public static void LJIJJLI(JsonObject jsonObject) {
        try {
            Set<String> setKeySet = jsonObject.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "keySet(...)");
            Iterator<T> it = setKeySet.iterator();
            while (it.hasNext()) {
                JsonObject asJsonObject = jsonObject.getAsJsonObject((String) it.next());
                Set<String> setKeySet2 = asJsonObject.keySet();
                Intrinsics.checkNotNullExpressionValue(setKeySet2, "keySet(...)");
                Iterator<T> it2 = setKeySet2.iterator();
                while (it2.hasNext()) {
                    JsonArray asJsonArray = asJsonObject.getAsJsonArray((String) it2.next());
                    Intrinsics.checkNotNull(asJsonArray);
                    Iterator<JsonElement> it3 = asJsonArray.iterator();
                    while (it3.hasNext()) {
                        it3.next().getAsJsonObject().getAsJsonObject("track_params").addProperty("tag", "result_ad");
                    }
                }
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.sea.man1.sea60", "mod3tagttrap", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x028f A[Catch: all -> 0x02c2, TryCatch #0 {all -> 0x02c2, blocks: (B:103:0x0281, B:104:0x0289, B:106:0x028f, B:108:0x02a1, B:109:0x02bc, B:110:0x02be), top: B:136:0x0281 }] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x031c  */
    @Override // X.C877570YOa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILL(com.ss.android.ugc.aweme.feed.model.Aweme r33) {
        /*
            Method dump skipped, instructions count: 861
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C215113190i.LJIILL(com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }

    @Override // X.C877570YOa, X.InterfaceC867880XuR
    public final void LIZIZ(View v, Aweme aweme) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        super.LIZIZ(v, aweme);
        InterfaceC215114190j interfaceC215114190j = this.LJFF;
        if (interfaceC215114190j != null) {
            interfaceC215114190j.onVisible();
        }
    }
}
