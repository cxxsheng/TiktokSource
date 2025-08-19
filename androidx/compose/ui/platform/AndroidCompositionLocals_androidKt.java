package androidx.compose.ui.platform;

import X.AnonymousClass0974;
import X.C02D6;
import X.C0F5S;
import X.C0F5X;
import X.C0F5Y;
import X.C0FAC;
import X.C0FAD;
import X.C0FH4;
import X.C0FH6;
import X.C0FH7;
import X.C0FH9;
import X.C0FHB;
import X.C0FHC;
import X.C0FTM;
import X.C1IOV;
import X.C385290Ewu;
import X.C385940Exx;
import X.C385950Exy;
import X.C385960Exz;
import X.C388910F6o;
import X.C393570FOm;
import X.InterfaceC1303250juS;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.saveable.SaveableStateRegistryKt;
import androidx.lifecycle.LifecycleOwner;
import androidx.savedstate.SavedStateRegistry;
import androidx.savedstate.SavedStateRegistryOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.ALambdaS140S0201000_8;
import kotlin.jvm.internal.ALambdaS30S1110000_18;
import kotlin.jvm.internal.ALambdaS329S0300000_8;
import kotlin.jvm.internal.ALambdaS481S0200000_8;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class AndroidCompositionLocals_androidKt {
    public static final C385950Exy LIZ = CompositionLocalKt.LIZJ(AFLambdaS304S0000000_8.get$arr$(30));
    public static final C385940Exx LIZIZ = new C385940Exx(AFLambdaS304S0000000_8.get$arr$(31));
    public static final C385940Exx LIZJ = new C385940Exx(AFLambdaS304S0000000_8.get$arr$(32));
    public static final C385940Exx LIZLLL = new C385940Exx(AFLambdaS304S0000000_8.get$arr$(33));
    public static final C385940Exx LJ = new C385940Exx(AFLambdaS304S0000000_8.get$arr$(34));
    public static final C385940Exx LJFF = new C385940Exx(AFLambdaS304S0000000_8.get$arr$(35));

    public static final C0FH9<LifecycleOwner> getLocalLifecycleOwner() {
        return LIZLLL;
    }

    public static final void LIZIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CompositionLocal ");
        sb.append(str);
        sb.append(" not present");
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalStateException(strRelease);
    }

    public static final void LIZ(AndroidComposeView androidComposeView, Function2<? super C0F5S, ? super Integer, Unit> function2, C0F5S c0f5s, int i) {
        String strValueOf;
        boolean z;
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(1396852028);
        Context context = androidComposeView.getContext();
        composerImplLJIJJLI.LJIILJJIL(-492369756);
        Object objLJII = composerImplLJIJJLI.LJII();
        C0F5S.LIZ.getClass();
        C0F5Y c0f5y = C0F5X.LIZIZ;
        if (objLJII == c0f5y) {
            Configuration configuration = new Configuration(context.getResources().getConfiguration());
            C388910F6o.LJIILIIL();
            objLJII = C388910F6o.LJ(configuration, C385960Exz.LIZ);
            composerImplLJIJJLI.LJIILIIL(objLJII);
        }
        composerImplLJIJJLI.LJJJJ(false);
        AnonymousClass0974 anonymousClass0974 = (AnonymousClass0974) objLJII;
        composerImplLJIJJLI.LJIILJJIL(-230243351);
        boolean zLJIIJJI = composerImplLJIJJLI.LJIIJJI(anonymousClass0974);
        Object objLJII2 = composerImplLJIJJLI.LJII();
        if (zLJIIJJI || objLJII2 == c0f5y) {
            objLJII2 = new ALambdaS892S0100000_8(anonymousClass0974, (AnonymousClass0974<Configuration>) 80);
            composerImplLJIJJLI.LJIILIIL(objLJII2);
        }
        composerImplLJIJJLI.LJJJJ(false);
        androidComposeView.setConfigurationChangeObserver((Function1) objLJII2);
        composerImplLJIJJLI.LJIILJJIL(-492369756);
        Object objLJII3 = composerImplLJIJJLI.LJII();
        if (objLJII3 == c0f5y) {
            objLJII3 = new C0FH7() { // from class: X.0FH6
            };
            composerImplLJIJJLI.LJIILIIL(objLJII3);
        }
        composerImplLJIJJLI.LJJJJ(false);
        C0FH6 c0fh6 = (C0FH6) objLJII3;
        C0FH4 viewTreeOwners = androidComposeView.getViewTreeOwners();
        if (viewTreeOwners != null) {
            composerImplLJIJJLI.LJIILJJIL(-492369756);
            Object objLJII4 = composerImplLJIJJLI.LJII();
            if (objLJII4 == c0f5y) {
                SavedStateRegistryOwner savedStateRegistryOwner = viewTreeOwners.LIZIZ;
                Object parent = androidComposeView.getParent();
                Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
                View view = (View) parent;
                Object tag = view.getTag(R.id.ev3);
                LinkedHashMap linkedHashMap = null;
                if (!(tag instanceof String) || (strValueOf = (String) tag) == null) {
                    strValueOf = String.valueOf(view.getId());
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(C0FAC.class.getSimpleName());
                sb.append(':');
                sb.append(strValueOf);
                String strRelease = StringBuilderCache.release(sb);
                SavedStateRegistry savedStateRegistry = savedStateRegistryOwner.getSavedStateRegistry();
                Bundle bundleConsumeRestoredStateForKey = savedStateRegistry.consumeRestoredStateForKey(strRelease);
                if (bundleConsumeRestoredStateForKey != null) {
                    linkedHashMap = new LinkedHashMap();
                    for (String str : bundleConsumeRestoredStateForKey.keySet()) {
                        ArrayList parcelableArrayList = bundleConsumeRestoredStateForKey.getParcelableArrayList(str);
                        Intrinsics.checkNotNull(parcelableArrayList, "null cannot be cast to non-null type java.util.ArrayList<kotlin.Any?>{ kotlin.collections.TypeAliasesKt.ArrayList<kotlin.Any?> }");
                        linkedHashMap.put(str, parcelableArrayList);
                    }
                }
                AFLambdaS360S0000000_8 aFLambdaS360S0000000_8 = AFLambdaS360S0000000_8.get$arr$(90);
                C385940Exx c385940Exx = SaveableStateRegistryKt.LIZ;
                final C02D6 c02d6 = new C02D6(linkedHashMap, aFLambdaS360S0000000_8);
                try {
                    savedStateRegistry.LIZIZ(strRelease, new InterfaceC1303250juS() { // from class: X.0FBN
                        @Override // X.InterfaceC1303250juS
                        public final Bundle saveState() {
                            ArrayList<? extends Parcelable> arrayList;
                            Map<String, List<Object>> mapLJFF = c02d6.LJFF();
                            Bundle bundle = new Bundle();
                            for (Map.Entry<String, List<Object>> entry : mapLJFF.entrySet()) {
                                String key = entry.getKey();
                                List<Object> value = entry.getValue();
                                if (value instanceof ArrayList) {
                                    arrayList = (ArrayList) value;
                                } else {
                                    arrayList = new ArrayList<>(value);
                                }
                                bundle.putParcelableArrayList(key, arrayList);
                            }
                            return bundle;
                        }
                    });
                    z = true;
                } catch (IllegalArgumentException unused) {
                    z = false;
                }
                objLJII4 = new C0FAD(c02d6, new ALambdaS30S1110000_18(z, savedStateRegistry, strRelease, 0));
                composerImplLJIJJLI.LJIILIIL(objLJII4);
            }
            composerImplLJIJJLI.LJJJJ(false);
            C0FAD c0fad = (C0FAD) objLJII4;
            C385290Ewu.LIZIZ(Unit.INSTANCE, new ALambdaS892S0100000_8(c0fad, 81), composerImplLJIJJLI);
            Configuration configuration2 = (Configuration) anonymousClass0974.getValue();
            composerImplLJIJJLI.LJIILJJIL(-485908294);
            composerImplLJIJJLI.LJIILJJIL(-492369756);
            Object objLJII5 = composerImplLJIJJLI.LJII();
            C0F5S.LIZ.getClass();
            C0F5Y c0f5y2 = C0F5X.LIZIZ;
            if (objLJII5 == c0f5y2) {
                objLJII5 = new C0FHB();
                composerImplLJIJJLI.LJIILIIL(objLJII5);
            }
            composerImplLJIJJLI.LJJJJ(false);
            final C0FHB c0fhb = (C0FHB) objLJII5;
            composerImplLJIJJLI.LJIILJJIL(-492369756);
            Object objLJII6 = composerImplLJIJJLI.LJII();
            Object obj = objLJII6;
            if (objLJII6 == c0f5y2) {
                Configuration configuration3 = new Configuration();
                if (configuration2 != null) {
                    configuration3.setTo(configuration2);
                }
                composerImplLJIJJLI.LJIILIIL(configuration3);
                obj = configuration3;
            }
            composerImplLJIJJLI.LJJJJ(false);
            final Configuration configuration4 = (Configuration) obj;
            composerImplLJIJJLI.LJIILJJIL(-492369756);
            Object objLJII7 = composerImplLJIJJLI.LJII();
            if (objLJII7 == c0f5y2) {
                objLJII7 = new ComponentCallbacks2() { // from class: X.0FHC
                    @Override // android.content.ComponentCallbacks
                    public final void onLowMemory() {
                        c0fhb.LIZ.clear();
                    }

                    @Override // android.content.ComponentCallbacks2
                    public final void onTrimMemory(int i2) {
                        c0fhb.LIZ.clear();
                    }

                    @Override // android.content.ComponentCallbacks
                    public final void onConfigurationChanged(Configuration configuration5) {
                        int iUpdateFrom = configuration4.updateFrom(configuration5);
                        Iterator<Map.Entry<C0FHA, WeakReference<C0FHD>>> it = c0fhb.LIZ.entrySet().iterator();
                        while (it.hasNext()) {
                            C0FHD c0fhd = it.next().getValue().get();
                            if (c0fhd == null || Configuration.needNewResources(iUpdateFrom, c0fhd.LIZIZ)) {
                                it.remove();
                            }
                        }
                        configuration4.setTo(configuration5);
                    }
                };
                composerImplLJIJJLI.LJIILIIL(objLJII7);
            }
            composerImplLJIJJLI.LJJJJ(false);
            C385290Ewu.LIZIZ(c0fhb, new ALambdaS481S0200000_8(context, (C0FHC) objLJII7, 32), composerImplLJIJJLI);
            composerImplLJIJJLI.LJJJJ(false);
            C385940Exx c385940Exx2 = LJFF;
            androidComposeView.getView();
            CompositionLocalKt.LIZIZ(new C393570FOm[]{LIZ.LIZIZ(anonymousClass0974.getValue()), LIZIZ.LIZIZ(context), LIZLLL.LIZIZ(viewTreeOwners.LIZ), LJ.LIZIZ(viewTreeOwners.LIZIZ), SaveableStateRegistryKt.LIZ.LIZIZ(c0fad), c385940Exx2.LIZIZ(androidComposeView), LIZJ.LIZIZ(c0fhb)}, C0FTM.LIZIZ(composerImplLJIJJLI, 1471621628, new ALambdaS329S0300000_8(androidComposeView, (AndroidComposeView) c0fh6, (C0FH6) function2, (Function2<? super C0F5S, ? super Integer, Unit>) 2)), composerImplLJIJJLI, 56);
            C1IOV c1iovLJJJJJL = composerImplLJIJJLI.LJJJJJL();
            if (c1iovLJJJJJL != null) {
                c1iovLJJJJJL.LIZLLL = new ALambdaS140S0201000_8(androidComposeView, (AndroidComposeView) function2, (Function2<? super C0F5S, ? super Integer, Unit>) i, 6);
                return;
            }
            return;
        }
        throw new IllegalStateException("Called when the ViewTreeOwnersAvailability is not yet in Available state");
    }
}
