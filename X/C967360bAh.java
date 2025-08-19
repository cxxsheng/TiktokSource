package X;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__ReversedViewsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0bAh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C967360bAh {
    public final String LIZ;
    public final List<InterfaceC967380bAj> LIZIZ;

    public C967360bAh(C963270b46 c963270b46) {
        final boolean z;
        this.LIZ = c963270b46.LIZJ();
        ArrayList arrayList = new ArrayList();
        for (String str : c963270b46.LIZIZ()) {
            C967370bAi c967370bAi = InterfaceC967380bAj.LIZ;
            final String strLIZ = c963270b46.LIZ();
            if (c963270b46.LIZLLL() != 0) {
                z = true;
            } else {
                z = false;
            }
            c967370bAi.getClass();
            final InterfaceC967380bAj interfaceC967380bAj = null;
            for (final String str2 : CollectionsKt__ReversedViewsKt.asReversed(StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"."}, false, 0, 6, (Object) null))) {
                if (interfaceC967380bAj == null) {
                    interfaceC967380bAj = new InterfaceC967380bAj(str2, strLIZ, z) { // from class: X.0bAq
                        public final String LIZIZ;
                        public final String LIZJ;
                        public final boolean LIZLLL;

                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // X.InterfaceC967380bAj
                        public final void LIZ(JsonElement jsonElement, C967400bAl c967400bAl) {
                            String string;
                            String asString;
                            if (!(jsonElement instanceof JsonObject)) {
                                c967400bAl.LIZIZ.add(new C967420bAn(2));
                                return;
                            }
                            JsonElement jsonElementLIZ = C5735025i.LIZ((JsonObject) jsonElement, this.LIZIZ);
                            boolean z2 = jsonElementLIZ instanceof JsonObject;
                            if (!z2 ? !(!(jsonElementLIZ instanceof JsonArray) ? (jsonElementLIZ instanceof JsonNull) : ((JsonArray) jsonElementLIZ).size() <= 0) : ((JsonObject) jsonElementLIZ).size() > 0) {
                                String str3 = this.LIZJ;
                                if (str3 != null && !StringsKt__StringsKt.isBlank(str3)) {
                                    if (z2) {
                                        asString = jsonElementLIZ.toString();
                                        Intrinsics.checkExpressionValueIsNotNull(asString, "toString()");
                                    } else if (jsonElementLIZ instanceof JsonPrimitive) {
                                        asString = jsonElementLIZ.getAsString();
                                        Intrinsics.checkExpressionValueIsNotNull(asString, "asString");
                                    } else if (jsonElementLIZ instanceof JsonArray) {
                                        asString = CollectionsKt___CollectionsKt.joinToString$default((Iterable) jsonElementLIZ, null, "[", "]", 0, null, AFLambdaS381S0000000_23.get$arr$(4), 25, null);
                                    } else {
                                        asString = "no_value";
                                    }
                                    c967400bAl.LIZIZ.add(new C967420bAn(new Regex(this.LIZJ).matches(asString), asString));
                                    return;
                                }
                                List<C967420bAn> list = c967400bAl.LIZIZ;
                                if (this.LIZLLL) {
                                    string = jsonElementLIZ.toString();
                                } else {
                                    string = "has_value";
                                }
                                Intrinsics.checkExpressionValueIsNotNull(string, "if (uploadRaw) checkTarg…String() else \"has_value\"");
                                list.add(new C967420bAn(true, string));
                                return;
                            }
                            c967400bAl.LIZIZ.add(new C967420bAn(2));
                        }

                        {
                            this.LIZIZ = str2;
                            this.LIZJ = strLIZ;
                            this.LIZLLL = z;
                        }
                    };
                } else {
                    final String strTrimEnd = StringsKt__StringsKt.trimEnd(str2, '[', ']');
                    interfaceC967380bAj = new InterfaceC967380bAj(strTrimEnd, interfaceC967380bAj) { // from class: X.0bAk
                        public final String LIZIZ;
                        public final InterfaceC967380bAj LIZJ;

                        {
                            this.LIZIZ = strTrimEnd;
                            this.LIZJ = interfaceC967380bAj;
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // X.InterfaceC967380bAj
                        public final void LIZ(JsonElement jsonElement, C967400bAl c967400bAl) {
                            List listListOf;
                            if (!(jsonElement instanceof JsonObject)) {
                                c967400bAl.LIZIZ.add(new C967420bAn(2));
                                return;
                            }
                            JsonElement jsonElementLIZ = C5735025i.LIZ((JsonObject) jsonElement, this.LIZIZ);
                            if (jsonElementLIZ.isJsonNull()) {
                                c967400bAl.LIZIZ.add(new C967420bAn(2));
                                return;
                            }
                            if (jsonElementLIZ instanceof JsonArray) {
                                listListOf = CollectionsKt___CollectionsKt.toList((Iterable) jsonElementLIZ);
                            } else {
                                listListOf = CollectionsKt__CollectionsJVMKt.listOf(jsonElementLIZ);
                            }
                            if (listListOf == null) {
                                return;
                            }
                            Iterator it = listListOf.iterator();
                            while (it.hasNext()) {
                                this.LIZJ.LIZ((JsonElement) it.next(), c967400bAl);
                            }
                        }
                    };
                }
            }
            if (interfaceC967380bAj != null) {
                arrayList.add(interfaceC967380bAj);
            }
        }
        this.LIZIZ = arrayList;
    }
}
