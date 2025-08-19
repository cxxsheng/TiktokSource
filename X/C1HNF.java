package X;

import O.O;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Trace;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.util.Xml;
import android.view.ContextThemeWrapper;
import android.view.InflateException;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.by.fastinflater.utils.InflateCancelException;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* renamed from: X.1HNF, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HNF {
    public static final ClassLoader LJIILJJIL = LayoutInflater.class.getClassLoader();
    public static final Map<String, Constructor<? extends View>> LJIILL = new ConcurrentHashMap();
    public static final Class<?>[] LJIILLIIL = {Context.class, AttributeSet.class};
    public boolean LIZ;
    public final boolean LIZIZ;
    public final C1HNK LIZLLL;
    public final C1HNM LJ;
    public LayoutInflater.Filter LJFF;
    public Map<String, Boolean> LJI;
    public TypedValue LJIIIIZZ;
    public volatile boolean LJIIIZ;
    public View LJIIJJI;
    public final byte[] LJII = new byte[0];
    public final Object LJIIJ = new Object();
    public final Map<Long, LinkedList> LJIIL = new ConcurrentHashMap(16);
    public final Map<Long, LinkedList> LJIILIIL = new ConcurrentHashMap(16);
    public final boolean LIZJ = true;

    public final LinkedList<View> LJIIJ() {
        long id = ThreadMethodProxy.currentThread().getId();
        if (((ConcurrentHashMap) this.LJIILIIL).containsKey(Long.valueOf(id))) {
            return (LinkedList) ((ConcurrentHashMap) this.LJIILIIL).get(Long.valueOf(id));
        }
        return null;
    }

    public final LinkedList<View> LJIIJJI() {
        long id = ThreadMethodProxy.currentThread().getId();
        if (((ConcurrentHashMap) this.LJIIL).containsKey(Long.valueOf(id))) {
            return (LinkedList) ((ConcurrentHashMap) this.LJIIL).get(Long.valueOf(id));
        }
        LinkedList<View> linkedList = new LinkedList<>();
        ((ConcurrentHashMap) this.LJIIL).put(Long.valueOf(id), linkedList);
        return linkedList;
    }

    public static void LIZIZ(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        int depth = xmlPullParser.getDepth();
        while (true) {
            int next = xmlPullParser.next();
            if (next == 3) {
                if (xmlPullParser.getDepth() <= depth) {
                    return;
                }
            } else if (next == 1) {
                return;
            }
        }
    }

    public static void LIZ(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        int next;
        do {
            next = xmlPullParser.next();
            if (next == 2) {
                return;
            }
        } while (next != 1);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(xmlPullParser.getPositionDescription());
        sb.append(": No start tag found!");
        throw new InflateException(StringBuilderCache.release(sb));
    }

    public static String LJIIIIZZ(String str, String str2) {
        if (str != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(str2);
            return StringBuilderCache.release(sb);
        }
        return str2;
    }

    public C1HNF(C1HNM c1hnm, boolean z) {
        this.LJ = c1hnm;
        this.LIZLLL = c1hnm.LIZLLL();
        this.LIZIZ = z;
    }

    public static String LJIIIZ(Context context, AttributeSet attributeSet) {
        int attributeSetSourceResId;
        if (Build.VERSION.SDK_INT >= 29 && (attributeSetSourceResId = Resources.getAttributeSetSourceResId(attributeSet)) != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(attributeSet.getPositionDescription());
            sb.append(" in ");
            sb.append(context.getResources().getResourceName(attributeSetSourceResId));
            return StringBuilderCache.release(sb);
        }
        return attributeSet.getPositionDescription();
    }

    public final View LIZLLL(String str, Context context, AttributeSet attributeSet) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        View viewLJFF = null;
        for (String str2 : C2283271EIo.LIZ) {
            try {
                viewLJFF = LJFF(context, attributeSet, str, str2);
            } catch (ClassNotFoundException unused) {
            }
            if (viewLJFF != null) {
                break;
            }
        }
        if (viewLJFF != null && C1HNQ.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("travelCreateView: [");
            sb.append(str);
            sb.append("][span: ");
            sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
            sb.append("]: ");
            sb.append(viewLJFF);
            C1HNS.LIZ(StringBuilderCache.release(sb));
        }
        if (viewLJFF != null) {
            return viewLJFF;
        }
        return LJFF(context, attributeSet, str, "android.view.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0, types: [X.1HNF] */
    /* JADX WARN: Type inference failed for: r7v0, types: [android.view.View, android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r7v1, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r7v2 */
    public final View LJIIL(XmlPullParser xmlPullParser, ViewGroup viewGroup, boolean z) {
        View viewLIZJ;
        ViewGroup.LayoutParams layoutParamsGenerateLayoutParams;
        ?? r7 = viewGroup;
        if (this.LIZ) {
            Trace.beginSection("inflate");
        }
        Context context = this.LJ.getContext();
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xmlPullParser);
        try {
            try {
                try {
                    LIZ(xmlPullParser);
                    String name = xmlPullParser.getName();
                    if ("merge".equals(name)) {
                        if (r7 != 0 && z) {
                            viewLIZJ = r7;
                            LJIILIIL(xmlPullParser, r7, context, attributeSetAsAttributeSet, false);
                        } else {
                            throw new InflateException("<merge /> can be used only with a valid ViewGroup root and attachToRoot=true");
                        }
                    } else {
                        viewLIZJ = LIZJ(context, attributeSetAsAttributeSet, r7, name, false);
                        if (r7 == 0) {
                            layoutParamsGenerateLayoutParams = null;
                        } else {
                            try {
                                layoutParamsGenerateLayoutParams = r7.generateLayoutParams(attributeSetAsAttributeSet);
                                if (!z) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLIZJ, layoutParamsGenerateLayoutParams);
                                }
                            } catch (InflateCancelException e) {
                                e = e;
                                r7 = viewLIZJ;
                                this.LJIIIZ = false;
                                LinkedList<View> linkedListLJIIJJI = LJIIJJI();
                                r7.setTag(R.id.xrr, linkedListLJIIJJI);
                                r7.setTag(R.id.xrs, Integer.valueOf(linkedListLJIIJJI.size()));
                                this.LJIIJJI = r7;
                                throw e;
                            }
                        }
                        LJIILIIL(xmlPullParser, viewLIZJ, viewLIZJ.getContext(), attributeSetAsAttributeSet, true);
                        if (r7 != 0 && z) {
                            r7.addView(viewLIZJ, layoutParamsGenerateLayoutParams);
                        }
                    }
                    synchronized (this.LJIIJ) {
                        this.LJIIJ.notify();
                    }
                    long id = ThreadMethodProxy.currentThread().getId();
                    ((ConcurrentHashMap) this.LJIIL).remove(Long.valueOf(id));
                    if (this.LIZ) {
                        Trace.endSection();
                    }
                    return viewLIZJ;
                } catch (Throwable th) {
                    synchronized (this.LJIIJ) {
                        this.LJIIJ.notify();
                        long id2 = ThreadMethodProxy.currentThread().getId();
                        ((ConcurrentHashMap) this.LJIIL).remove(Long.valueOf(id2));
                        if (this.LIZ) {
                            Trace.endSection();
                        }
                        throw th;
                    }
                }
            } catch (InflateCancelException e2) {
                e = e2;
            }
        } catch (XmlPullParserException e3) {
            throw new InflateException(e3.getMessage(), e3);
        } catch (Exception e4) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(LJIIIZ(context, attributeSetAsAttributeSet));
            sb.append(": ");
            sb.append(e4.getMessage());
            throw new InflateException(StringBuilderCache.release(sb), e4);
        }
    }

    public static void LJI(Context context, AttributeSet attributeSet, String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LJIIIZ(context, attributeSet));
        sb.append(": Class not allowed to be inflated ");
        sb.append(LJIIIIZZ(str2, str));
        throw new InflateException(StringBuilderCache.release(sb));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.reflect.Constructor] */
    public final Constructor LJII(Context context, AttributeSet attributeSet, String str, String str2) throws NoSuchMethodException, SecurityException {
        Constructor<? extends View> constructorLIZ;
        String strLJIIIIZZ = LJIIIIZZ(str2, str);
        Class clsAsSubclass = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(strLJIIIIZZ, false, this.LJ.getContext().getClassLoader()).asSubclass(View.class);
        LayoutInflater.Filter filter = this.LJFF;
        if (filter != 0 && clsAsSubclass != 0 && !filter.onLoadClass(clsAsSubclass)) {
            LJI(context, attributeSet, str, str2);
            throw null;
        }
        try {
            clsAsSubclass = clsAsSubclass.getConstructor(LJIILLIIL);
            constructorLIZ = clsAsSubclass;
        } catch (NoSuchMethodException unused) {
            constructorLIZ = C1HNA.LIZ(clsAsSubclass, LJIILLIIL);
        }
        if (constructorLIZ != null) {
            constructorLIZ.setAccessible(true);
            return constructorLIZ;
        }
        new StringBuilder();
        throw new NoSuchMethodException(O.C(strLJIIIIZZ, " no Constructor 2"));
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View LJFF(android.content.Context r10, android.util.AttributeSet r11, java.lang.String r12, java.lang.String r13) {
        /*
            Method dump skipped, instructions count: 326
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1HNF.LJFF(android.content.Context, android.util.AttributeSet, java.lang.String, java.lang.String):android.view.View");
    }

    public final View LIZJ(Context context, AttributeSet attributeSet, View view, String str, boolean z) {
        boolean z2;
        boolean z3;
        View viewLJ;
        int[] iArr;
        if (str.equals("view")) {
            str = attributeSet.getAttributeValue(null, "class");
        }
        if (!z && this.LIZJ) {
            C1HNK c1hnk = this.LIZLLL;
            if (!c1hnk.LIZ()) {
                iArr = null;
            } else {
                iArr = c1hnk.LJ.LIZJ;
            }
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr);
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
            if (resourceId != 0) {
                context = new ContextThemeWrapper(context, resourceId);
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        try {
            LinkedList<View> linkedListLJIIJ = LJIIJ();
            if (linkedListLJIIJ != null && !linkedListLJIIJ.isEmpty()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (str.indexOf(46) == -1) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z2) {
                viewLJ = linkedListLJIIJ.pollFirst();
                if (viewLJ.getParent() != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) viewLJ.getParent(), viewLJ);
                }
            } else {
                viewLJ = LJ(context, attributeSet, view, str, z3);
            }
            if (viewLJ == null) {
                if (-1 == str.indexOf(46)) {
                    viewLJ = LIZLLL(str, context, attributeSet);
                } else {
                    viewLJ = LJFF(context, attributeSet, str, null);
                }
            }
            LJIIJJI().add(viewLJ);
            return viewLJ;
        } catch (InflateException e) {
            throw e;
        } catch (ClassNotFoundException e2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(LJIIIZ(context, attributeSet));
            sb.append(": Error inflating class ");
            sb.append(str);
            throw new InflateException(StringBuilderCache.release(sb), e2);
        } catch (Exception e3) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(LJIIIZ(context, attributeSet));
            sb2.append(": Error inflating class ");
            sb2.append(str);
            throw new InflateException(StringBuilderCache.release(sb2), e3);
        }
    }

    public final View LJ(Context context, AttributeSet attributeSet, View view, String str, boolean z) {
        View viewOnCreateView;
        Constructor<? extends View> constructor;
        Constructor<? extends View> constructor2;
        View viewCreateView = null;
        if (z && str.equals("blink")) {
            C1HNK c1hnk = this.LIZLLL;
            if (!c1hnk.LIZ()) {
                constructor = null;
            } else {
                constructor = c1hnk.LJII.LIZLLL;
            }
            if (constructor != null) {
                C1HNK c1hnk2 = this.LIZLLL;
                if (!c1hnk2.LIZ()) {
                    constructor2 = null;
                } else {
                    constructor2 = c1hnk2.LJII.LIZLLL;
                }
                if (constructor2 != null) {
                    try {
                        return constructor2.newInstance(context, attributeSet);
                    } catch (Exception e) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("createBlink[");
                        sb.append(str);
                        sb.append("]: ");
                        sb.append(e.getLocalizedMessage());
                        C1HNS.LIZ(StringBuilderCache.release(sb));
                    }
                }
            }
            return null;
        }
        if (this.LJ.getFactory2() != null) {
            viewOnCreateView = this.LJ.getFactory2().onCreateView(view, str, context, attributeSet);
        } else if (this.LJ.getFactory() != null) {
            viewOnCreateView = this.LJ.getFactory().onCreateView(str, context, attributeSet);
        } else {
            viewOnCreateView = null;
        }
        if (this.LIZIZ && viewOnCreateView == null) {
            System.currentTimeMillis();
            LayoutInflater layoutInflaterLJ = this.LJ.LJ();
            C1HNW c1hnw = (C1HNW) ((HashMap) C19514011Gd.LIZ).get(str);
            if (c1hnw != null) {
                viewCreateView = c1hnw.createView(layoutInflaterLJ, context, attributeSet);
            }
            viewOnCreateView = viewCreateView;
        }
        if (viewOnCreateView == null && this.LJ.LIZIZ() != null) {
            return this.LJ.LIZIZ().onCreateView(view, str, context, attributeSet);
        }
        return viewOnCreateView;
    }

    /* JADX WARN: Code restructure failed: missing block: B:124:0x0236, code lost:
    
        r3 = r31.getAttributeValue(null, "layout");
        r1 = com.bytedance.memoryx.StringBuilderCache.get();
        r1.append("You must specify a valid layout reference. The layout ID ");
        r1.append(r3);
        r1.append(" is not valid.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x0256, code lost:
    
        throw new android.view.InflateException(com.bytedance.memoryx.StringBuilderCache.release(r1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x025e, code lost:
    
        throw new android.view.InflateException("You must specify a layout in the include tag: <include layout=\"@layout/layoutID\" />");
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x0277, code lost:
    
        if (r11 == false) goto L138;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x027d, code lost:
    
        if (android.os.Build.VERSION.SDK_INT < 26) goto L138;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x027f, code lost:
    
        r29.restoreDefaultFocus();
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x0282, code lost:
    
        if (r32 == false) goto L180;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x0284, code lost:
    
        X.C1HNZ.LIZ(r29);
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x0287, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:180:?, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILIIL(org.xmlpull.v1.XmlPullParser r28, android.view.View r29, android.content.Context r30, android.util.AttributeSet r31, boolean r32) throws org.xmlpull.v1.XmlPullParserException, android.content.res.Resources.NotFoundException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 656
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1HNF.LJIILIIL(org.xmlpull.v1.XmlPullParser, android.view.View, android.content.Context, android.util.AttributeSet, boolean):void");
    }
}
