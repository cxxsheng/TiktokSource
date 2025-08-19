package androidx.compose.ui.platform;

import X.C0EX3;
import X.C0EYM;
import X.C0F5K;
import X.C0FHM;
import X.C0FIR;
import X.C0FIT;
import X.C0FJU;
import X.C0FJX;
import X.C0FK2;
import X.C0FLL;
import X.C0FLM;
import X.C0FLQ;
import X.C0FM5;
import X.C0FM6;
import X.C0FM7;
import X.C0FMD;
import X.C0FML;
import X.C0FMM;
import X.C0FMU;
import X.C0FMX;
import X.C0FNC;
import X.C1CWG;
import X.C370530EXw;
import X.C385330Ewy;
import X.C391690FHg;
import X.C391700FHh;
import X.C391720FHj;
import X.C391750FHm;
import X.C391850FHw;
import X.C392750FLi;
import X.C392760FLj;
import X.C392800FLn;
import X.C392940FMb;
import X.C393080FMp;
import X.C393110FMs;
import X.C393120FMt;
import X.C393130FMu;
import X.C393320FNn;
import X.C393340FNp;
import Y.ARunnableS345S0100000_8;
import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.SpannableString;
import android.view.View;
import android.view.ViewStructure;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.autofill.AutofillId;
import android.view.contentcapture.ContentCaptureSession;
import androidx.collection.RenamedArrayMap;
import androidx.collection.RenamedArraySet;
import androidx.collection.RenamedSparseArrayCompat;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.semantics.SemanticsConfigurationKt;
import androidx.compose.ui.semantics.SemanticsNode;
import androidx.compose.ui.semantics.SemanticsProperties;
import androidx.compose.ui.state.ToggleableState;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.channels.Channel;

/* loaded from: classes54.dex */
public final class AndroidComposeViewAccessibilityDelegateCompat extends AccessibilityDelegateCompat implements DefaultLifecycleObserver, ByteXGenericLifecycleObserver {
    public static final int[] N = {R.id.qu, R.id.qv, R.id.q6, R.id.re, R.id.rh, R.id.ri, R.id.rj, R.id.rk, R.id.rm, R.id.rn, R.id.qw, R.id.qx, R.id.qy, R.id.qz, R.id.q0, R.id.q1, R.id.q2, R.id.q3, R.id.q4, R.id.q5, R.id.q7, R.id.q8, R.id.q9, R.id.q__res_0x7f0a031b, R.id.q_, R.id.q__res_0x7f0a031d, R.id.q__res_0x7f0a031e, R.id.ra, R.id.rc, R.id.rd, R.id.rf, R.id.rg};
    public Map<Integer, C393130FMu> A;
    public final RenamedArraySet<Integer> B;
    public final HashMap<Integer, Integer> C;
    public final HashMap<Integer, Integer> D;
    public final String E;
    public final String F;
    public final C0FJX G;
    public final Map<Integer, C392800FLn> H;
    public C392800FLn I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f5082J;
    public final ARunnableS345S0100000_8 K;
    public final List<C0FMM> L;
    public final Function1<C0FMM, Unit> M;
    public final AndroidComposeView a;
    public int b = Integer.MIN_VALUE;
    public final Function1<? super AccessibilityEvent, Boolean> c = new ALambdaS892S0100000_8(this, 78);
    public final AccessibilityManager d;
    public final C0FM5 e;
    public final C0FM7 f;
    public List<AccessibilityServiceInfo> g;
    public TranslateStatus h;
    public final TransmitHandler i;
    public final C1CWG j;
    public int k;
    public AccessibilityNodeInfo l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f5083m;
    public final HashMap<Integer, C385330Ewy> n;
    public final HashMap<Integer, C385330Ewy> o;
    public final RenamedSparseArrayCompat<RenamedSparseArrayCompat<CharSequence>> p;
    public final RenamedSparseArrayCompat<Map<CharSequence, Integer>> q;
    public int r;
    public Integer s;

    /* renamed from: t, reason: collision with root package name */
    public final RenamedArraySet<LayoutNode> f5084t;
    public final Channel<Unit> u;
    public boolean v;
    public C0FMD w;
    public final RenamedArrayMap<Integer, C393120FMt> x;
    public final RenamedArraySet<Integer> y;
    public C0FMX z;

    public enum TranslateStatus {
        SHOW_ORIGINAL,
        SHOW_TRANSLATED
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onCreate(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onDestroy(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onPause(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onResume(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    public final boolean LJIIZILJ() {
        if (LJIJ() || this.w != null) {
            return true;
        }
        return false;
    }

    public final boolean LJIJ() {
        if (this.d.isEnabled() && (!this.g.isEmpty())) {
            return true;
        }
        return false;
    }

    public final Map<Integer, C393130FMu> LJIIIZ() {
        SemanticsNode semanticsNode;
        boolean z;
        if (this.v) {
            this.v = false;
            SemanticsNode semanticsNodeLIZ = this.a.getSemanticsOwner().LIZ();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (semanticsNodeLIZ.LIZJ.LJJIJL() && semanticsNodeLIZ.LIZJ.LJJIJIL()) {
                C370530EXw c370530EXwLJ = semanticsNodeLIZ.LJ();
                C0FLL.LIZLLL(new Region(MathKt__MathJVMKt.roundToInt(c370530EXwLJ.LIZ), MathKt__MathJVMKt.roundToInt(c370530EXwLJ.LIZIZ), MathKt__MathJVMKt.roundToInt(c370530EXwLJ.LIZJ), MathKt__MathJVMKt.roundToInt(c370530EXwLJ.LIZLLL)), semanticsNodeLIZ, linkedHashMap, semanticsNodeLIZ, new Region());
            }
            this.A = linkedHashMap;
            if (LJIJ()) {
                this.C.clear();
                this.D.clear();
                C393130FMu c393130FMu = LJIIIZ().get(-1);
                if (c393130FMu != null) {
                    semanticsNode = c393130FMu.LIZ;
                } else {
                    semanticsNode = null;
                }
                Intrinsics.checkNotNull(semanticsNode);
                int i = 1;
                if (semanticsNode.LIZJ.r == LayoutDirection.Rtl) {
                    z = true;
                } else {
                    z = false;
                }
                List listLJJIL = LJJIL(CollectionsKt__CollectionsKt.mutableListOf(semanticsNode), z);
                int lastIndex = CollectionsKt__CollectionsKt.getLastIndex(listLJJIL);
                if (1 <= lastIndex) {
                    while (true) {
                        ArrayList arrayList = (ArrayList) listLJJIL;
                        int i2 = ((SemanticsNode) arrayList.get(i - 1)).LJI;
                        int i3 = ((SemanticsNode) arrayList.get(i)).LJI;
                        this.C.put(Integer.valueOf(i2), Integer.valueOf(i3));
                        this.D.put(Integer.valueOf(i3), Integer.valueOf(i2));
                        if (i == lastIndex) {
                            break;
                        }
                        i++;
                    }
                }
            }
        }
        return this.A;
    }

    public final void LJIJJ() {
        C0FMD c0fmd = this.w;
        if (c0fmd == null || Build.VERSION.SDK_INT < 29) {
            return;
        }
        if (!this.x.isEmpty()) {
            List list = CollectionsKt___CollectionsKt.toList(this.x.values());
            ArrayList arrayList = new ArrayList(list.size());
            int size = list.size();
            for (int i = 0; i < size; i++) {
                arrayList.add(((C393120FMt) list.get(i)).LIZ);
            }
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 34) {
                C393080FMp.LIZ((ContentCaptureSession) c0fmd.LIZ, arrayList);
            } else if (i2 >= 29) {
                ViewStructure viewStructureLIZIZ = C0FML.LIZIZ((ContentCaptureSession) c0fmd.LIZ, c0fmd.LIZIZ);
                C393110FMs.LIZ(viewStructureLIZIZ).putBoolean("TREAT_AS_VIEW_TREE_APPEARING", true);
                C0FML.LIZLLL((ContentCaptureSession) c0fmd.LIZ, viewStructureLIZIZ);
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    C0FML.LIZLLL((ContentCaptureSession) c0fmd.LIZ, (ViewStructure) arrayList.get(i3));
                }
                ViewStructure viewStructureLIZIZ2 = C0FML.LIZIZ((ContentCaptureSession) c0fmd.LIZ, c0fmd.LIZIZ);
                C393110FMs.LIZ(viewStructureLIZIZ2).putBoolean("TREAT_AS_VIEW_TREE_APPEARED", true);
                C0FML.LIZLLL((ContentCaptureSession) c0fmd.LIZ, viewStructureLIZIZ2);
            }
            this.x.clear();
        }
        if (!this.y.isEmpty()) {
            List list2 = CollectionsKt___CollectionsKt.toList(this.y);
            ArrayList arrayList2 = new ArrayList(list2.size());
            int size2 = list2.size();
            for (int i4 = 0; i4 < size2; i4++) {
                arrayList2.add(Long.valueOf(((Number) list2.get(i4)).intValue()));
            }
            long[] longArray = CollectionsKt___CollectionsKt.toLongArray(arrayList2);
            int i5 = Build.VERSION.SDK_INT;
            if (i5 >= 34) {
                ContentCaptureSession contentCaptureSession = (ContentCaptureSession) c0fmd.LIZ;
                C0FNC c0fncLIZ = C392940FMb.LIZ(c0fmd.LIZIZ);
                Objects.requireNonNull(c0fncLIZ);
                C0FML.LJFF(contentCaptureSession, (AutofillId) c0fncLIZ.LIZ, longArray);
            } else if (i5 >= 29) {
                ViewStructure viewStructureLIZIZ3 = C0FML.LIZIZ((ContentCaptureSession) c0fmd.LIZ, c0fmd.LIZIZ);
                C393110FMs.LIZ(viewStructureLIZIZ3).putBoolean("TREAT_AS_VIEW_TREE_APPEARING", true);
                C0FML.LIZLLL((ContentCaptureSession) c0fmd.LIZ, viewStructureLIZIZ3);
                ContentCaptureSession contentCaptureSession2 = (ContentCaptureSession) c0fmd.LIZ;
                C0FNC c0fncLIZ2 = C392940FMb.LIZ(c0fmd.LIZIZ);
                Objects.requireNonNull(c0fncLIZ2);
                C0FML.LJFF(contentCaptureSession2, (AutofillId) c0fncLIZ2.LIZ, longArray);
                ViewStructure viewStructureLIZIZ4 = C0FML.LIZIZ((ContentCaptureSession) c0fmd.LIZ, c0fmd.LIZIZ);
                C393110FMs.LIZ(viewStructureLIZIZ4).putBoolean("TREAT_AS_VIEW_TREE_APPEARED", true);
                C0FML.LIZLLL((ContentCaptureSession) c0fmd.LIZ, viewStructureLIZIZ4);
            }
            this.y.clear();
        }
    }

    @Override // androidx.core.view.AccessibilityDelegateCompat
    public final C1CWG getAccessibilityNodeProvider(View view) {
        return this.j;
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onStart(LifecycleOwner lifecycleOwner) {
        LJIILLIIL(true);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onStop(LifecycleOwner lifecycleOwner) {
        LJIILLIIL(false);
    }

    public static C391850FHw LJIILJJIL(C0FLM c0flm) {
        return (C391850FHw) SemanticsConfigurationKt.LIZ(c0flm, SemanticsProperties.LJJ);
    }

    public final void LJIJJLI(LayoutNode layoutNode) {
        if (this.f5084t.add(layoutNode)) {
            this.u.mo3514trySendJP2dKIU(Unit.INSTANCE);
        }
    }

    public final int LJJII(int i) {
        if (i == this.a.getSemanticsOwner().LIZ().LJI) {
            return -1;
        }
        return i;
    }

    public final void LIZLLL(int i) {
        if (this.x.containsKey(Integer.valueOf(i))) {
            this.x.remove(Integer.valueOf(i));
        } else {
            this.y.add(Integer.valueOf(i));
        }
    }

    public final void updateHoveredVirtualView(int i) {
        int i2 = this.b;
        if (i2 == i) {
            return;
        }
        this.b = i;
        LJJIIZI(i, 128, null, null);
        LJJIIZI(i2, 256, null, null);
    }

    public static boolean LJIIJ(SemanticsNode semanticsNode) {
        boolean z;
        Object objLIZ = SemanticsConfigurationKt.LIZ(semanticsNode.LIZLLL, SemanticsProperties.LJJII);
        C393320FNn c393320FNn = (C393320FNn) SemanticsConfigurationKt.LIZ(semanticsNode.LIZLLL, SemanticsProperties.LJIJ);
        if (objLIZ != null) {
            z = true;
        } else {
            z = false;
        }
        Boolean bool = (Boolean) SemanticsConfigurationKt.LIZ(semanticsNode.LIZLLL, SemanticsProperties.LJJIFFI);
        if (bool != null) {
            bool.booleanValue();
            if (c393320FNn == null || c393320FNn.LIZ != 4) {
                return true;
            }
            return z;
        }
        return z;
    }

    public static C391700FHh LJIILL(C0FLM c0flm) {
        Function1 function1;
        ArrayList arrayList = new ArrayList();
        C392750FLi c392750FLi = (C392750FLi) SemanticsConfigurationKt.LIZ(c0flm, C392760FLj.LIZ);
        if (c392750FLi != null && (function1 = (Function1) c392750FLi.LIZIZ) != null && ((Boolean) function1.invoke(arrayList)).booleanValue()) {
            return (C391700FHh) arrayList.get(0);
        }
        return null;
    }

    public static final boolean LJJI(C385330Ewy c385330Ewy) {
        if (c385330Ewy.LIZ.invoke().floatValue() <= 0.0f || c385330Ewy.LIZJ) {
            if (c385330Ewy.LIZ.invoke().floatValue() < c385330Ewy.LIZIZ.invoke().floatValue() && c385330Ewy.LIZJ) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static final boolean LJJIFFI(C385330Ewy c385330Ewy) {
        if (c385330Ewy.LIZ.invoke().floatValue() >= c385330Ewy.LIZIZ.invoke().floatValue() || c385330Ewy.LIZJ) {
            if (c385330Ewy.LIZ.invoke().floatValue() > 0.0f && c385330Ewy.LIZJ) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static CharSequence LJJIZ(CharSequence charSequence) {
        if (charSequence != null && charSequence.length() != 0) {
            int i = 100000;
            if (charSequence.length() > 100000) {
                if (Character.isHighSurrogate(charSequence.charAt(99999)) && Character.isLowSurrogate(charSequence.charAt(100000))) {
                    i = 99999;
                }
                CharSequence charSequenceSubSequence = charSequence.subSequence(0, i);
                Intrinsics.checkNotNull(charSequenceSubSequence, "null cannot be cast to non-null type T of androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.trimToSize");
                return charSequenceSubSequence;
            }
            return charSequence;
        }
        return charSequence;
    }

    public final int LJII(SemanticsNode semanticsNode) {
        if (!semanticsNode.LIZLLL.LIZLLL(SemanticsProperties.LIZIZ)) {
            C0FLM c0flm = semanticsNode.LIZLLL;
            C0FLQ<C0FJU> c0flq = SemanticsProperties.LJJI;
            if (c0flm.LIZLLL(c0flq)) {
                return C0FJU.LIZ(((C0FJU) semanticsNode.LIZLLL.LJ(c0flq)).LIZ);
            }
        }
        return this.r;
    }

    public final int LJIIIIZZ(SemanticsNode semanticsNode) {
        if (!semanticsNode.LIZLLL.LIZLLL(SemanticsProperties.LIZIZ)) {
            C0FLM c0flm = semanticsNode.LIZLLL;
            C0FLQ<C0FJU> c0flq = SemanticsProperties.LJJI;
            if (c0flm.LIZLLL(c0flq)) {
                return (int) (((C0FJU) semanticsNode.LIZLLL.LJ(c0flq)).LIZ >> 32);
            }
        }
        return this.r;
    }

    public final void LJIILLIIL(boolean z) {
        if (z) {
            LJJJ(this.a.getSemanticsOwner().LIZ());
        } else {
            LJJJI(this.a.getSemanticsOwner().LIZ());
        }
        LJIJJ();
    }

    public final boolean LJIJI(SemanticsNode semanticsNode) {
        Object objFirstOrNull;
        boolean z;
        List list = (List) SemanticsConfigurationKt.LIZ(semanticsNode.LIZLLL, SemanticsProperties.LIZIZ);
        if (list != null) {
            objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) list);
        } else {
            objFirstOrNull = null;
        }
        if (objFirstOrNull == null && LJIIL(semanticsNode) == null && LJIIJJI(semanticsNode) == null && !LJIIJ(semanticsNode)) {
            z = false;
        } else {
            z = true;
        }
        if (!semanticsNode.LIZLLL.b && (!semanticsNode.LJIIJJI() || !z)) {
            return false;
        }
        return true;
    }

    public final boolean LJJIIZ(AccessibilityEvent accessibilityEvent) {
        if (!LJIJ()) {
            return false;
        }
        if (accessibilityEvent.getEventType() == 2048 || accessibilityEvent.getEventType() == 32768) {
            this.f5083m = true;
        }
        try {
            return this.c.invoke(accessibilityEvent).booleanValue();
        } finally {
            this.f5083m = false;
        }
    }

    public final void LJJJI(SemanticsNode semanticsNode) {
        if (this.w == null) {
            return;
        }
        LIZLLL(semanticsNode.LJI);
        List<SemanticsNode> listLJIIIZ = semanticsNode.LJIIIZ();
        int size = listLJIIIZ.size();
        for (int i = 0; i < size; i++) {
            LJJJI(listLJIIIZ.get(i));
        }
    }

    public static String LJIILIIL(SemanticsNode semanticsNode) {
        C391850FHw c391850FHw;
        if (semanticsNode == null) {
            return null;
        }
        C0FLM c0flm = semanticsNode.LIZLLL;
        C0FLQ<List<String>> c0flq = SemanticsProperties.LIZIZ;
        if (c0flm.LIZLLL(c0flq)) {
            return C393340FNp.LIZ((List) semanticsNode.LIZLLL.LJ(c0flq), Constants.ACCEPT_TIME_SEPARATOR_SP, null, 62);
        }
        if (semanticsNode.LIZLLL.LIZLLL(C392760FLj.LJII)) {
            C391850FHw c391850FHwLJIILJJIL = LJIILJJIL(semanticsNode.LIZLLL);
            if (c391850FHwLJIILJJIL == null) {
                return null;
            }
            return c391850FHwLJIILJJIL.a;
        }
        List list = (List) SemanticsConfigurationKt.LIZ(semanticsNode.LIZLLL, SemanticsProperties.LJIJJ);
        if (list == null || (c391850FHw = (C391850FHw) CollectionsKt___CollectionsKt.firstOrNull(list)) == null) {
            return null;
        }
        return c391850FHw.a;
    }

    public final Rect LIZIZ(C393130FMu c393130FMu) {
        Rect rect = c393130FMu.LIZIZ;
        long jLIZLLL = this.a.LIZLLL(C0EX3.LIZ(rect.left, rect.top));
        long jLIZLLL2 = this.a.LIZLLL(C0EX3.LIZ(rect.right, rect.bottom));
        return new Rect((int) Math.floor(C0EYM.LIZLLL(jLIZLLL)), (int) Math.floor(C0EYM.LJ(jLIZLLL)), (int) Math.ceil(C0EYM.LIZLLL(jLIZLLL2)), (int) Math.ceil(C0EYM.LJ(jLIZLLL2)));
    }

    public final SpannableString LJIIL(SemanticsNode semanticsNode) {
        SpannableString spannableStringLIZ;
        C391850FHw c391850FHw;
        this.a.getFontFamilyResolver();
        C391850FHw c391850FHwLJIILJJIL = LJIILJJIL(semanticsNode.LIZLLL);
        SpannableString spannableStringLIZ2 = null;
        if (c391850FHwLJIILJJIL != null) {
            spannableStringLIZ = C0FIT.LIZ(c391850FHwLJIILJJIL, this.a.getDensity(), this.G);
        } else {
            spannableStringLIZ = null;
        }
        SpannableString spannableString = (SpannableString) LJJIZ(spannableStringLIZ);
        List list = (List) SemanticsConfigurationKt.LIZ(semanticsNode.LIZLLL, SemanticsProperties.LJIJJ);
        if (list != null && (c391850FHw = (C391850FHw) CollectionsKt___CollectionsKt.firstOrNull(list)) != null) {
            spannableStringLIZ2 = C0FIT.LIZ(c391850FHw, this.a.getDensity(), this.G);
        }
        SpannableString spannableString2 = (SpannableString) LJJIZ(spannableStringLIZ2);
        if (spannableString == null) {
            return spannableString2;
        }
        return spannableString;
    }

    public final void LJJIJIIJIL(int i) {
        C0FMX c0fmx = this.z;
        if (c0fmx != null) {
            if (i != c0fmx.LIZ.LJI) {
                return;
            }
            if (SystemClock.uptimeMillis() - c0fmx.LJFF <= 1000) {
                AccessibilityEvent accessibilityEventCreateEvent = createEvent(LJJII(c0fmx.LIZ.LJI), 131072);
                accessibilityEventCreateEvent.setFromIndex(c0fmx.LIZLLL);
                accessibilityEventCreateEvent.setToIndex(c0fmx.LJ);
                accessibilityEventCreateEvent.setAction(c0fmx.LIZIZ);
                accessibilityEventCreateEvent.setMovementGranularity(c0fmx.LIZJ);
                accessibilityEventCreateEvent.getText().add(LJIILIIL(c0fmx.LIZ));
                LJJIIZ(accessibilityEventCreateEvent);
            }
        }
        this.z = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0078 A[Catch: all -> 0x00e8, TryCatch #1 {all -> 0x00e8, blocks: (B:18:0x005b, B:19:0x005e, B:23:0x0070, B:25:0x0078, B:31:0x0088, B:32:0x008b, B:34:0x0091, B:36:0x009a, B:37:0x00ab, B:39:0x00b2, B:40:0x00bb, B:22:0x006d), top: B:54:0x001d }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00dd  */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v2, types: [androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00d8 -> B:19:0x005e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZJ(kotlin.coroutines.Continuation<? super kotlin.Unit> r11) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 239
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.LIZJ(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void LJJIJL(LayoutNode layoutNode) {
        if (!layoutNode.LJJIJIL() || this.a.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().containsKey(layoutNode)) {
            return;
        }
        int i = layoutNode.b;
        C385330Ewy c385330Ewy = this.n.get(Integer.valueOf(i));
        C385330Ewy c385330Ewy2 = this.o.get(Integer.valueOf(i));
        if (c385330Ewy == null && c385330Ewy2 == null) {
            return;
        }
        AccessibilityEvent accessibilityEventCreateEvent = createEvent(i, 4096);
        if (c385330Ewy != null) {
            accessibilityEventCreateEvent.setScrollX((int) c385330Ewy.LIZ.invoke().floatValue());
            accessibilityEventCreateEvent.setMaxScrollX((int) c385330Ewy.LIZIZ.invoke().floatValue());
        }
        if (c385330Ewy2 != null) {
            accessibilityEventCreateEvent.setScrollY((int) c385330Ewy2.LIZ.invoke().floatValue());
            accessibilityEventCreateEvent.setMaxScrollY((int) c385330Ewy2.LIZIZ.invoke().floatValue());
        }
        LJJIIZ(accessibilityEventCreateEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0146  */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0FM5] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0FM7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public AndroidComposeViewAccessibilityDelegateCompat(androidx.compose.ui.platform.AndroidComposeView r14) {
        /*
            Method dump skipped, instructions count: 332
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.<init>(androidx.compose.ui.platform.AndroidComposeView):void");
    }

    public final String LJIIJJI(SemanticsNode semanticsNode) throws Resources.NotFoundException {
        float fFloatValue;
        boolean z;
        int iCoerceIn;
        C0FLM c0flm = semanticsNode.LIZLLL;
        SemanticsProperties semanticsProperties = SemanticsProperties.LIZ;
        Object objLIZ = SemanticsConfigurationKt.LIZ(c0flm, SemanticsProperties.LIZJ);
        ToggleableState toggleableState = (ToggleableState) SemanticsConfigurationKt.LIZ(semanticsNode.LIZLLL, SemanticsProperties.LJJII);
        C393320FNn c393320FNn = (C393320FNn) SemanticsConfigurationKt.LIZ(semanticsNode.LIZLLL, SemanticsProperties.LJIJ);
        if (toggleableState != null) {
            int i = C0F5K.LIZ[toggleableState.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3 && objLIZ == null) {
                        objLIZ = this.a.getContext().getResources().getString(R.string.__res_0x7f114e08);
                    }
                } else if (c393320FNn != null && c393320FNn.LIZ == 2 && objLIZ == null) {
                    objLIZ = this.a.getContext().getResources().getString(R.string.__res_0x7f116470);
                }
            } else if (c393320FNn != null && c393320FNn.LIZ == 2 && objLIZ == null) {
                objLIZ = this.a.getContext().getResources().getString(R.string.__res_0x7f11647d);
            }
        }
        Boolean bool = (Boolean) SemanticsConfigurationKt.LIZ(semanticsNode.LIZLLL, SemanticsProperties.LJJIFFI);
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            if ((c393320FNn == null || c393320FNn.LIZ != 4) && objLIZ == null) {
                if (zBooleanValue) {
                    objLIZ = this.a.getContext().getResources().getString(R.string.__res_0x7f117a99);
                } else {
                    objLIZ = this.a.getContext().getResources().getString(R.string.__res_0x7f116384);
                }
            }
        }
        C0FM6 c0fm6 = (C0FM6) SemanticsConfigurationKt.LIZ(semanticsNode.LIZLLL, SemanticsProperties.LIZLLL);
        if (c0fm6 != null) {
            C0FM6 c0fm62 = C0FM6.LIZLLL;
            if (c0fm6 != C0FM6.LIZLLL) {
                if (objLIZ == null) {
                    ClosedFloatingPointRange<Float> closedFloatingPointRange = c0fm6.LIZIZ;
                    if (closedFloatingPointRange.getEndInclusive().floatValue() - closedFloatingPointRange.getStart().floatValue() == 0.0f) {
                        fFloatValue = 0.0f;
                    } else {
                        fFloatValue = (c0fm6.LIZ - closedFloatingPointRange.getStart().floatValue()) / (closedFloatingPointRange.getEndInclusive().floatValue() - closedFloatingPointRange.getStart().floatValue());
                    }
                    float fCoerceIn = RangesKt___RangesKt.coerceIn(fFloatValue, 0.0f, 1.0f);
                    if (fCoerceIn == 0.0f) {
                        iCoerceIn = 0;
                    } else {
                        if (fCoerceIn == 1.0f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        iCoerceIn = 100;
                        if (!z) {
                            iCoerceIn = RangesKt___RangesKt.coerceIn(MathKt__MathJVMKt.roundToInt(fCoerceIn * 100), 1, 99);
                        }
                    }
                    objLIZ = this.a.getContext().getResources().getString(R.string.__res_0x7f118abf, Integer.valueOf(iCoerceIn));
                }
            } else if (objLIZ == null) {
                objLIZ = this.a.getContext().getResources().getString(R.string.__res_0x7f114dfa);
            }
        }
        return (String) objLIZ;
    }

    public final void LJJJ(SemanticsNode semanticsNode) {
        C392750FLi c392750FLi;
        Function1 function1;
        C0FNC c0fncLIZ;
        AutofillId autofillIdLIZ;
        NodeCoordinator nodeCoordinatorLIZJ;
        C370530EXw c370530EXwLJJIIJ;
        String strLJIIIIZZ;
        Function1 function12;
        if (this.w == null) {
            return;
        }
        C0FLM c0flm = semanticsNode.LIZLLL;
        Object objLIZ = SemanticsConfigurationKt.LIZ(c0flm, SemanticsProperties.LJIL);
        if (this.h == TranslateStatus.SHOW_ORIGINAL && Intrinsics.areEqual(objLIZ, Boolean.TRUE)) {
            C392750FLi c392750FLi2 = (C392750FLi) SemanticsConfigurationKt.LIZ(c0flm, C392760FLj.LJIIIZ);
            if (c392750FLi2 != null && (function12 = (Function1) c392750FLi2.LIZIZ) != null) {
                function12.invoke(Boolean.FALSE);
            }
        } else if (this.h == TranslateStatus.SHOW_TRANSLATED && Intrinsics.areEqual(objLIZ, Boolean.FALSE) && (c392750FLi = (C392750FLi) SemanticsConfigurationKt.LIZ(c0flm, C392760FLj.LJIIIZ)) != null && (function1 = (Function1) c392750FLi.LIZIZ) != null) {
            function1.invoke(Boolean.TRUE);
        }
        int i = semanticsNode.LJI;
        C0FMD c0fmd = this.w;
        if (c0fmd != null && Build.VERSION.SDK_INT >= 29 && (c0fncLIZ = C392940FMb.LIZ(this.a)) != null) {
            if (semanticsNode.LJIIIIZZ() != null) {
                autofillIdLIZ = c0fmd.LIZ(r0.LJI);
                if (autofillIdLIZ != null) {
                }
            } else {
                autofillIdLIZ = (AutofillId) c0fncLIZ.LIZ;
            }
            C393120FMt c393120FMt = new C393120FMt(C0FML.LIZJ((ContentCaptureSession) c0fmd.LIZ, autofillIdLIZ, semanticsNode.LJI));
            C0FLM c0flm2 = semanticsNode.LIZLLL;
            if (!c0flm2.LIZLLL(SemanticsProperties.LJJIII)) {
                List list = (List) SemanticsConfigurationKt.LIZ(c0flm2, SemanticsProperties.LJIJJ);
                if (list != null) {
                    C0FMU.LIZ((ViewStructure) c393120FMt.LIZ, "android.widget.TextView");
                    C0FMU.LIZLLL((ViewStructure) c393120FMt.LIZ, C393340FNp.LIZ(list, "\n", null, 62));
                }
                C391850FHw c391850FHw = (C391850FHw) SemanticsConfigurationKt.LIZ(c0flm2, SemanticsProperties.LJJ);
                if (c391850FHw != null) {
                    C0FMU.LIZ((ViewStructure) c393120FMt.LIZ, "android.widget.EditText");
                    C0FMU.LIZLLL((ViewStructure) c393120FMt.LIZ, c391850FHw);
                }
                List list2 = (List) SemanticsConfigurationKt.LIZ(c0flm2, SemanticsProperties.LIZIZ);
                if (list2 != null) {
                    C0FMU.LIZIZ((ViewStructure) c393120FMt.LIZ, C393340FNp.LIZ(list2, "\n", null, 62));
                }
                C393320FNn c393320FNn = (C393320FNn) SemanticsConfigurationKt.LIZ(c0flm2, SemanticsProperties.LJIJ);
                if (c393320FNn != null && (strLJIIIIZZ = C0FLL.LJIIIIZZ(c393320FNn.LIZ)) != null) {
                    C0FMU.LIZ((ViewStructure) c393120FMt.LIZ, strLJIIIIZZ);
                }
                C391700FHh c391700FHhLJIILL = LJIILL(c0flm2);
                if (c391700FHhLJIILL != null) {
                    C0FHM c0fhm = c391700FHhLJIILL.LIZ;
                    C0FMU.LJ((ViewStructure) c393120FMt.LIZ, C0FIR.LIZJ(c0fhm.LIZIZ.LIZ.LIZIZ) * c0fhm.LJI.getDensity() * c0fhm.LJI.getFontScale(), 0, 0, 0);
                }
                SemanticsNode semanticsNodeLJIIIIZZ = semanticsNode.LJIIIIZZ();
                if (semanticsNodeLJIIIIZZ != null && (nodeCoordinatorLIZJ = semanticsNode.LIZJ()) != null && nodeCoordinatorLIZJ.isAttached()) {
                    c370530EXwLJJIIJ = C0FK2.LIZLLL(semanticsNodeLJIIIIZZ.LIZ, 8).LJJIIJ(nodeCoordinatorLIZJ, true);
                } else {
                    c370530EXwLJJIIJ = C370530EXw.LJ;
                }
                float f = c370530EXwLJJIIJ.LIZ;
                float f2 = c370530EXwLJJIIJ.LIZIZ;
                C0FMU.LIZJ((ViewStructure) c393120FMt.LIZ, (int) f, (int) f2, 0, 0, (int) (c370530EXwLJJIIJ.LIZJ - f), (int) (c370530EXwLJJIIJ.LIZLLL - f2));
                if (this.y.contains(Integer.valueOf(i))) {
                    this.y.remove(Integer.valueOf(i));
                } else {
                    this.x.put(Integer.valueOf(i), c393120FMt);
                }
            }
        }
        List<SemanticsNode> listLJIIIZ = semanticsNode.LJIIIZ();
        int size = listLJIIIZ.size();
        for (int i2 = 0; i2 < size; i2++) {
            LJJJ(listLJIIIZ.get(i2));
        }
    }

    public static final float LJJ(float f, float f2) {
        if (Math.signum(f) == Math.signum(f2)) {
            if (Math.abs(f) >= Math.abs(f2)) {
                return f2;
            }
            return f;
        }
        return 0.0f;
    }

    public static final boolean LJIL(C385330Ewy c385330Ewy, float f) {
        if (f >= 0.0f || c385330Ewy.LIZ.invoke().floatValue() <= 0.0f) {
            if (f > 0.0f && c385330Ewy.LIZ.invoke().floatValue() < c385330Ewy.LIZIZ.invoke().floatValue()) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final void LJJIIJZLJL(int i, String str) {
        C0FMD c0fmd = this.w;
        if (c0fmd == null || Build.VERSION.SDK_INT < 29) {
            return;
        }
        AutofillId autofillIdLIZ = c0fmd.LIZ(i);
        if (autofillIdLIZ != null) {
            C0FML.LJ((ContentCaptureSession) c0fmd.LIZ, autofillIdLIZ, str);
        } else {
            "Invalid content capture ID".toString();
            throw new IllegalStateException("Invalid content capture ID");
        }
    }

    public final AccessibilityEvent createEvent(int i, int i2) {
        C393130FMu c393130FMu;
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i2);
        accessibilityEventObtain.setEnabled(true);
        accessibilityEventObtain.setClassName("android.view.View");
        accessibilityEventObtain.setPackageName(this.a.getContext().getPackageName());
        accessibilityEventObtain.setSource(this.a, i);
        if (LJIJ() && (c393130FMu = LJIIIZ().get(Integer.valueOf(i))) != null) {
            C0FLM c0flmLJII = c393130FMu.LIZ.LJII();
            SemanticsProperties semanticsProperties = SemanticsProperties.LIZ;
            accessibilityEventObtain.setPassword(c0flmLJII.LIZLLL(SemanticsProperties.LJJIII));
        }
        return accessibilityEventObtain;
    }

    public final void LJJIII(SemanticsNode semanticsNode, C392800FLn c392800FLn) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        List<SemanticsNode> listLJIIIZ = semanticsNode.LJIIIZ();
        int size = listLJIIIZ.size();
        for (int i = 0; i < size; i++) {
            SemanticsNode semanticsNode2 = listLJIIIZ.get(i);
            if (LJIIIZ().containsKey(Integer.valueOf(semanticsNode2.LJI))) {
                if (!c392800FLn.LIZJ.contains(Integer.valueOf(semanticsNode2.LJI))) {
                    LJIJJLI(semanticsNode.LIZJ);
                    return;
                }
                linkedHashSet.add(Integer.valueOf(semanticsNode2.LJI));
            }
        }
        Iterator<Integer> it = c392800FLn.LIZJ.iterator();
        while (it.hasNext()) {
            if (!linkedHashSet.contains(Integer.valueOf(it.next().intValue()))) {
                LJIJJLI(semanticsNode.LIZJ);
                return;
            }
        }
        List<SemanticsNode> listLJIIIZ2 = semanticsNode.LJIIIZ();
        int size2 = listLJIIIZ2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            SemanticsNode semanticsNode3 = listLJIIIZ2.get(i2);
            if (LJIIIZ().containsKey(Integer.valueOf(semanticsNode3.LJI))) {
                Object obj = ((LinkedHashMap) this.H).get(Integer.valueOf(semanticsNode3.LJI));
                Intrinsics.checkNotNull(obj);
                LJJIII(semanticsNode3, (C392800FLn) obj);
            }
        }
    }

    public final void LJJIIJ(SemanticsNode semanticsNode, C392800FLn c392800FLn) {
        List<SemanticsNode> listLJIIIZ = semanticsNode.LJIIIZ();
        int size = listLJIIIZ.size();
        for (int i = 0; i < size; i++) {
            SemanticsNode semanticsNode2 = listLJIIIZ.get(i);
            if (LJIIIZ().containsKey(Integer.valueOf(semanticsNode2.LJI)) && !c392800FLn.LIZJ.contains(Integer.valueOf(semanticsNode2.LJI))) {
                LJJJ(semanticsNode2);
            }
        }
        for (Map.Entry entry : ((LinkedHashMap) this.H).entrySet()) {
            if (!LJIIIZ().containsKey(entry.getKey())) {
                LIZLLL(((Number) entry.getKey()).intValue());
            }
        }
        List<SemanticsNode> listLJIIIZ2 = semanticsNode.LJIIIZ();
        int size2 = listLJIIIZ2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            SemanticsNode semanticsNode3 = listLJIIIZ2.get(i2);
            if (LJIIIZ().containsKey(Integer.valueOf(semanticsNode3.LJI)) && this.H.containsKey(Integer.valueOf(semanticsNode3.LJI))) {
                Object obj = ((LinkedHashMap) this.H).get(Integer.valueOf(semanticsNode3.LJI));
                Intrinsics.checkNotNull(obj);
                LJJIIJ(semanticsNode3, (C392800FLn) obj);
            }
        }
    }

    public final void LJJIJIL(LayoutNode layoutNode, RenamedArraySet<Integer> renamedArraySet) {
        C0FLM c0flmLJIJJ;
        LayoutNode layoutNodeLIZJ;
        if (!layoutNode.LJJIJIL() || this.a.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().containsKey(layoutNode)) {
            return;
        }
        int size = this.f5084t.size();
        for (int i = 0; i < size; i++) {
            if (C0FLL.LJ(this.f5084t.valueAt(i), layoutNode)) {
                return;
            }
        }
        if ((layoutNode.x.LIZJ(8) || (layoutNode = C0FLL.LIZJ(layoutNode, AFLambdaS360S0000000_8.get$arr$(87))) != null) && (c0flmLJIJJ = layoutNode.LJIJJ()) != null) {
            if (!c0flmLJIJJ.b && (layoutNodeLIZJ = C0FLL.LIZJ(layoutNode, AFLambdaS360S0000000_8.get$arr$(86))) != null) {
                layoutNode = layoutNodeLIZJ;
            }
            int i2 = layoutNode.b;
            if (!renamedArraySet.add(Integer.valueOf(i2))) {
                return;
            }
            LJJIIZI(LJJII(i2), 2048, 1, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00b6 A[LOOP:1: B:8:0x002b->B:25:0x00b6, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00c3 A[EDGE_INSN: B:53:0x00c3->B:30:0x00c3 BREAK  A[LOOP:2: B:16:0x004c->B:27:0x00bc]] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d9 A[EDGE_INSN: B:51:0x00d9->B:31:0x00d9 BREAK  A[LOOP:1: B:8:0x002b->B:25:0x00b6], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List LJJIL(java.util.List r16, boolean r17) {
        /*
            Method dump skipped, instructions count: 358
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.LJJIL(java.util.List, boolean):java.util.List");
    }

    public final void LJJIJIIJI(int i, int i2, String str) {
        AccessibilityEvent accessibilityEventCreateEvent = createEvent(LJJII(i), 32);
        accessibilityEventCreateEvent.setContentChangeTypes(i2);
        if (str != null) {
            accessibilityEventCreateEvent.getText().add(str);
        }
        LJJIIZ(accessibilityEventCreateEvent);
    }

    public final void LJI(SemanticsNode semanticsNode, ArrayList<SemanticsNode> arrayList, Map<Integer, List<SemanticsNode>> map) {
        boolean z;
        if (semanticsNode.LIZJ.r == LayoutDirection.Rtl) {
            z = true;
        } else {
            z = false;
        }
        boolean zBooleanValue = ((Boolean) semanticsNode.LJII().LJI(SemanticsProperties.LJIIL, AFLambdaS304S0000000_8.get$arr$(28))).booleanValue();
        if (zBooleanValue || LJIJI(semanticsNode)) {
            if (LJIIIZ().keySet().contains(Integer.valueOf(semanticsNode.LJI))) {
                arrayList.add(semanticsNode);
            }
            if (zBooleanValue) {
                map.put(Integer.valueOf(semanticsNode.LJI), LJJIL(CollectionsKt___CollectionsKt.toMutableList((Collection) semanticsNode.LJI(!semanticsNode.LIZIZ, false)), z));
                return;
            }
        }
        List<SemanticsNode> listLJI = semanticsNode.LJI(!semanticsNode.LIZIZ, false);
        int size = listLJI.size();
        for (int i = 0; i < size; i++) {
            LJI(listLJI.get(i), arrayList, map);
        }
    }

    public final boolean LJ(int i, long j, boolean z) {
        C0FLQ<C385330Ewy> c0flq;
        C385330Ewy c385330Ewy;
        int i2;
        if (!Intrinsics.areEqual(ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), ThreadMethodProxy.currentThread())) {
            return false;
        }
        Collection<C393130FMu> collectionValues = LJIIIZ().values();
        if (!C0EYM.LIZIZ(j, C0EYM.LIZLLL)) {
            if (!Float.isNaN(C0EYM.LIZLLL(j)) && !Float.isNaN(C0EYM.LJ(j))) {
                if (z) {
                    c0flq = SemanticsProperties.LJIILLIIL;
                } else if (!z) {
                    c0flq = SemanticsProperties.LJIILL;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
                if (!(collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
                    for (C393130FMu c393130FMu : collectionValues) {
                        Rect rect = c393130FMu.LIZIZ;
                        float f = rect.left;
                        float f2 = rect.top;
                        float f3 = rect.right;
                        float f4 = rect.bottom;
                        if (C0EYM.LIZLLL(j) >= f && C0EYM.LIZLLL(j) < f3 && C0EYM.LJ(j) >= f2 && C0EYM.LJ(j) < f4 && (c385330Ewy = (C385330Ewy) SemanticsConfigurationKt.LIZ(c393130FMu.LIZ.LJII(), c0flq)) != null) {
                            boolean z2 = c385330Ewy.LIZJ;
                            if (z2) {
                                i2 = -i;
                            } else {
                                i2 = i;
                            }
                            if ((i == 0 && z2) || i2 < 0) {
                                if (c385330Ewy.LIZ.invoke().floatValue() > 0.0f) {
                                    return true;
                                }
                            } else if (c385330Ewy.LIZ.invoke().floatValue() < c385330Ewy.LIZIZ.invoke().floatValue()) {
                                return true;
                            }
                        }
                    }
                }
            } else {
                "Offset argument contained a NaN value.".toString();
                throw new IllegalStateException("Offset argument contained a NaN value.");
            }
        }
        return false;
    }

    public final boolean LJJIIZI(int i, int i2, Integer num, List<String> list) {
        if (i != Integer.MIN_VALUE && LJIIZILJ()) {
            AccessibilityEvent accessibilityEventCreateEvent = createEvent(i, i2);
            if (num != null) {
                accessibilityEventCreateEvent.setContentChangeTypes(num.intValue());
            }
            if (list != null) {
                accessibilityEventCreateEvent.setContentDescription(C393340FNp.LIZ(list, Constants.ACCEPT_TIME_SEPARATOR_SP, null, 62));
            }
            return LJJIIZ(accessibilityEventCreateEvent);
        }
        return false;
    }

    public final boolean LJJIJLIJ(SemanticsNode semanticsNode, int i, int i2, boolean z) {
        String strLJIILIIL;
        Integer numValueOf;
        Integer numValueOf2;
        C0FLM c0flm = semanticsNode.LIZLLL;
        C0FLQ<C392750FLi<Function3<Integer, Integer, Boolean, Boolean>>> c0flq = C392760FLj.LJI;
        boolean z2 = false;
        if (c0flm.LIZLLL(c0flq) && C0FLL.LIZ(semanticsNode)) {
            Function3 function3 = (Function3) ((C392750FLi) semanticsNode.LIZLLL.LJ(c0flq)).LIZIZ;
            if (function3 == null) {
                return false;
            }
            return ((Boolean) function3.invoke(Integer.valueOf(i), Integer.valueOf(i2), Boolean.valueOf(z))).booleanValue();
        }
        if ((i == i2 && i2 == this.r) || (strLJIILIIL = LJIILIIL(semanticsNode)) == null) {
            return false;
        }
        if (i < 0 || i != i2 || i2 > strLJIILIIL.length()) {
            i = -1;
        }
        this.r = i;
        if (strLJIILIIL.length() > 0) {
            z2 = true;
        }
        int iLJJII = LJJII(semanticsNode.LJI);
        Integer numValueOf3 = null;
        if (z2) {
            numValueOf = Integer.valueOf(this.r);
            numValueOf2 = Integer.valueOf(this.r);
            numValueOf3 = Integer.valueOf(strLJIILIIL.length());
        } else {
            numValueOf = null;
            numValueOf2 = null;
        }
        LJJIIZ(LJFF(iLJJII, numValueOf, numValueOf2, numValueOf3, strLJIILIIL));
        LJJIJIIJIL(semanticsNode.LJI);
        return true;
    }

    public final void LIZ(int i, AccessibilityNodeInfo accessibilityNodeInfo, String str, Bundle bundle) {
        SemanticsNode semanticsNode;
        int length;
        C391700FHh c391700FHhLJIILL;
        long jLJIJI;
        C370530EXw c370530EXwLIZIZ;
        C393130FMu c393130FMu = LJIIIZ().get(Integer.valueOf(i));
        if (c393130FMu != null && (semanticsNode = c393130FMu.LIZ) != null) {
            String strLJIILIIL = LJIILIIL(semanticsNode);
            if (Intrinsics.areEqual(str, this.E)) {
                Integer num = this.C.get(Integer.valueOf(i));
                if (num != null) {
                    accessibilityNodeInfo.getExtras().putInt(str, num.intValue());
                    return;
                }
                return;
            }
            if (Intrinsics.areEqual(str, this.F)) {
                Integer num2 = this.D.get(Integer.valueOf(i));
                if (num2 == null) {
                    return;
                }
                accessibilityNodeInfo.getExtras().putInt(str, num2.intValue());
                return;
            }
            if (semanticsNode.LIZLLL.LIZLLL(C392760FLj.LIZ) && bundle != null && Intrinsics.areEqual(str, "android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY")) {
                int i2 = bundle.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_START_INDEX", -1);
                int i3 = bundle.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_LENGTH", -1);
                if (i3 > 0 && i2 >= 0) {
                    if (strLJIILIIL != null) {
                        length = strLJIILIIL.length();
                    } else {
                        length = UserPublishActiveness.INVALID_VALUE;
                    }
                    if (i2 >= length || (c391700FHhLJIILL = LJIILL(semanticsNode.LIZLLL)) == null) {
                        return;
                    }
                    ArrayList arrayList = new ArrayList();
                    int i4 = 0;
                    do {
                        int i5 = i2 + i4;
                        RectF rectF = null;
                        if (i5 >= c391700FHhLJIILL.LIZ.LIZ.length()) {
                            arrayList.add(null);
                        } else {
                            C391690FHg c391690FHg = c391700FHhLJIILL.LIZIZ;
                            c391690FHg.LIZJ(i5);
                            C391720FHj c391720FHj = (C391720FHj) ((ArrayList) c391690FHg.LJII).get(C391750FHm.LIZ(i5, c391690FHg.LJII));
                            C370530EXw c370530EXwLIZLLL = c391720FHj.LIZ.LJI(c391720FHj.LIZIZ(i5)).LIZLLL(C0EX3.LIZ(0.0f, c391720FHj.LJFF));
                            NodeCoordinator nodeCoordinatorLIZJ = semanticsNode.LIZJ();
                            if (nodeCoordinatorLIZJ != null && nodeCoordinatorLIZJ.isAttached()) {
                                jLJIJI = nodeCoordinatorLIZJ.LJIJI(C0EYM.LIZIZ);
                            } else {
                                jLJIJI = C0EYM.LIZIZ;
                            }
                            C370530EXw c370530EXwLIZLLL2 = c370530EXwLIZLLL.LIZLLL(jLJIJI);
                            C370530EXw c370530EXwLJ = semanticsNode.LJ();
                            if (c370530EXwLIZLLL2.LIZJ > c370530EXwLJ.LIZ && c370530EXwLJ.LIZJ > c370530EXwLIZLLL2.LIZ && c370530EXwLIZLLL2.LIZLLL > c370530EXwLJ.LIZIZ && c370530EXwLJ.LIZLLL > c370530EXwLIZLLL2.LIZIZ && (c370530EXwLIZIZ = c370530EXwLIZLLL2.LIZIZ(c370530EXwLJ)) != null) {
                                long jLIZLLL = this.a.LIZLLL(C0EX3.LIZ(c370530EXwLIZIZ.LIZ, c370530EXwLIZIZ.LIZIZ));
                                long jLIZLLL2 = this.a.LIZLLL(C0EX3.LIZ(c370530EXwLIZIZ.LIZJ, c370530EXwLIZIZ.LIZLLL));
                                rectF = new RectF(C0EYM.LIZLLL(jLIZLLL), C0EYM.LJ(jLIZLLL), C0EYM.LIZLLL(jLIZLLL2), C0EYM.LJ(jLIZLLL2));
                            }
                            arrayList.add(rectF);
                        }
                        i4++;
                    } while (i4 < i3);
                    accessibilityNodeInfo.getExtras().putParcelableArray(str, (Parcelable[]) arrayList.toArray(new RectF[0]));
                    return;
                }
                return;
            }
            C0FLM c0flm = semanticsNode.LIZLLL;
            C0FLQ<String> c0flq = SemanticsProperties.LJIJI;
            if (c0flm.LIZLLL(c0flq) && bundle != null && Intrinsics.areEqual(str, "androidx.compose.ui.semantics.testTag")) {
                String str2 = (String) SemanticsConfigurationKt.LIZ(semanticsNode.LIZLLL, c0flq);
                if (str2 == null) {
                    return;
                }
                accessibilityNodeInfo.getExtras().putCharSequence(str, str2);
                return;
            }
            if (!Intrinsics.areEqual(str, "androidx.compose.ui.semantics.id")) {
                return;
            }
            accessibilityNodeInfo.getExtras().putInt(str, semanticsNode.LJI);
        }
    }

    public final AccessibilityEvent LJFF(int i, Integer num, Integer num2, Integer num3, CharSequence charSequence) {
        AccessibilityEvent accessibilityEventCreateEvent = createEvent(i, 8192);
        if (num != null) {
            accessibilityEventCreateEvent.setFromIndex(num.intValue());
        }
        if (num2 != null) {
            accessibilityEventCreateEvent.setToIndex(num2.intValue());
        }
        if (num3 != null) {
            accessibilityEventCreateEvent.setItemCount(num3.intValue());
        }
        if (charSequence != null) {
            accessibilityEventCreateEvent.getText().add(charSequence);
        }
        return accessibilityEventCreateEvent;
    }
}
