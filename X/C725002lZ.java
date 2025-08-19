package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.express.command.FunctionCommand;
import com.bytedance.express.command.IdentifierCommand;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ruler.base.interfaces.Func;
import com.bytedance.ruler.base.interfaces.Operator;
import com.bytedance.ruler.model.RuleModel;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.02lZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C725002lZ {
    public final C725102la LIZ = new C725102la();
    public final HashMap<String, C725102la> LIZIZ = new HashMap<>();

    public final C725102la LIZJ(String str) {
        C725102la c725102la = this.LIZIZ.get(str);
        if (c725102la == null) {
            C725102la c725102la2 = new C725102la();
            this.LIZIZ.put(str, c725102la2);
            return c725102la2;
        }
        return c725102la;
    }

    public static List<C1GIA> LIZIZ(C725102la c725102la, C724902lY c724902lY, int i) {
        AbstractC725402ld abstractC725402ld;
        ArrayList arrayList = new ArrayList();
        InterfaceC719102kc interfaceC719102kc = c724902lY.LIZ;
        if (interfaceC719102kc instanceof IdentifierCommand) {
            String str = ((IdentifierCommand) interfaceC719102kc).LIZ;
            HashMap<String, C025X<?>> map = C02AQ.LIZ;
            if (map.containsKey(str)) {
                arrayList.add(c725102la.LIZ(map.get(str).getValue()));
            } else if (C5727025a.LIZ.containsKey(str)) {
                C1GIC c1gicLIZIZ = c725102la.LIZIZ(str);
                c1gicLIZIZ.LJFF = true;
                arrayList.add(c1gicLIZIZ);
            } else {
                arrayList.add(c725102la.LIZIZ(str));
            }
        } else if (interfaceC719102kc instanceof C719802kj) {
            arrayList.add(c725102la.LIZ(((C719802kj) interfaceC719102kc).LIZ));
        } else {
            if (interfaceC719102kc instanceof C719702ki) {
                Operator operator = ((C719702ki) interfaceC719102kc).LIZ;
                if (operator.getSymbol().equals("matches") && C721202kx.LJIL) {
                    abstractC725402ld = new AbstractC725402ld() { // from class: X.1GIF
                        @Override // X.AbstractC725402ld
                        public final List<C1GIA> LIZIZ(C725102la c725102la2, C724902lY c724902lY2, int i2) {
                            Collection<String> collectionAsList;
                            Boolean bool;
                            List<C1GIA> listLIZIZ = C725002lZ.LIZIZ(c725102la2, c724902lY2.LIZIZ.get(0), i2);
                            List<C1GIA> listLIZIZ2 = C725002lZ.LIZIZ(c725102la2, c724902lY2.LIZIZ.get(1), i2);
                            C1GIC c1gic = (C1GIC) listLIZIZ.get(0);
                            Object obj = ((C725602lf) listLIZIZ2.get(0)).LIZJ;
                            String str2 = c1gic.LIZJ;
                            C1GIB c1gib = c725102la2.LJI.get(str2);
                            if (c1gib == null) {
                                c1gib = new C1GIB();
                                c725102la2.LJI.put(str2, c1gib);
                            }
                            c1gib.LJFF(i2);
                            c1gic.LIZ(c1gib);
                            if (obj instanceof String) {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(obj);
                                collectionAsList = arrayList2;
                            } else if (obj instanceof String[]) {
                                collectionAsList = Arrays.asList((Object[]) obj);
                            } else if (obj instanceof Collection) {
                                collectionAsList = (Collection) obj;
                            } else {
                                throw new IllegalArgumentException();
                            }
                            ArrayList arrayList3 = new ArrayList();
                            for (String str3 : collectionAsList) {
                                C21285418Bl c21285418Bl = c1gib.LIZJ;
                                String[] strArrSplit = str3.split("/");
                                for (int i3 = 0; i3 < strArrSplit.length; i3++) {
                                    String str4 = strArrSplit[i3];
                                    char[] cArr = {'$', '*', '+', '.', '?', '^', '|', '\\', '(', '[', '{'};
                                    int i4 = 0;
                                    while (true) {
                                        if (i4 < str4.length()) {
                                            int i5 = 0;
                                            while (cArr[i5] != str4.charAt(i4)) {
                                                i5++;
                                                if (i5 >= 11) {
                                                    break;
                                                }
                                            }
                                            bool = Boolean.TRUE;
                                            break;
                                        }
                                        bool = Boolean.FALSE;
                                        break;
                                        i4++;
                                    }
                                    if (!bool.booleanValue()) {
                                        C21285418Bl c21285418Bl2 = c21285418Bl.LIZ.get(strArrSplit[i3]);
                                        if (c21285418Bl2 == null) {
                                            c21285418Bl2 = new C21285418Bl();
                                            c21285418Bl.LIZ.put(strArrSplit[i3], c21285418Bl2);
                                        }
                                        c21285418Bl = c21285418Bl2;
                                    }
                                }
                                C1GI3 c1gi3 = new C1GI3(Collections.singletonList(str3));
                                c21285418Bl.LIZIZ.add(c1gi3);
                                arrayList3.add(c1gi3);
                            }
                            return arrayList3;
                        }
                    };
                } else {
                    abstractC725402ld = (AbstractC725402ld) ((HashMap) C1F9O.LIZ).get(operator.getSymbol());
                    if (abstractC725402ld == null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("unsupported graph build operator = ");
                        sb.append(operator.getSymbol());
                        throw new IllegalArgumentException(StringBuilderCache.release(sb));
                    }
                }
                return abstractC725402ld.LIZ(c725102la, c724902lY, i);
            }
            if (interfaceC719102kc instanceof FunctionCommand) {
                Func func = ((FunctionCommand) interfaceC719102kc).LIZ;
                AbstractC725402ld abstractC725402ld2 = (AbstractC725402ld) ((HashMap) C1F9O.LIZIZ).get(func.getSymbol());
                if (abstractC725402ld2 != null) {
                    return abstractC725402ld2.LIZ(c725102la, c724902lY, i);
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("unsupported graph build func = ");
                sb2.append(func.getSymbol());
                throw new IllegalArgumentException(StringBuilderCache.release(sb2));
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((C1GIA) it.next()).LJFF(i);
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ(C724902lY c724902lY, int i, JsonObject jsonObject, RuleModel ruleModel, C725102la c725102la) {
        c725102la.getClass();
        String string = jsonObject.toString();
        C725502le c725502le = c725102la.LIZIZ.get(string);
        if (c725502le == null) {
            c725502le = new C725502le(jsonObject);
            c725102la.LIZIZ.put(string, c725502le);
        }
        c725502le.LIZIZ = i;
        try {
            ArrayList<C724902lY> arrayList = c724902lY.LIZIZ;
            if (arrayList == null || arrayList.isEmpty()) {
                InterfaceC719102kc interfaceC719102kc = c724902lY.LIZ;
                if (interfaceC719102kc instanceof C719802kj) {
                    T t2 = ((C719802kj) interfaceC719102kc).LIZ;
                    if ((t2 instanceof Boolean) && ((Boolean) t2).booleanValue()) {
                        c725102la.LJFF.add(c725502le);
                        return;
                    }
                    return;
                }
            }
            Iterator<C1GIA> it = LIZIZ(c725102la, c724902lY, i).iterator();
            while (it.hasNext()) {
                it.next().LIZ(c725502le);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.rul3.fff.digraph.DiGraphBuilder", "addCommandTree", "java/lang/Throwable", ProfileManager.VERSION);
            c725102la.LJ.add(ruleModel);
        }
    }
}
