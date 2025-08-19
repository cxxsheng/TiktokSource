package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.webx.WebXEnv;
import com.bytedance.webx.context.IContextItem;
import com.bytedance.webx.core.IExtendableControl;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.TreeMap;

/* renamed from: X.0W92, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0W92 implements C0W8Q {
    public final WebXEnv LIZ;
    public final IExtendableControl LIZIZ;
    public final ArrayList<IContextItem> LIZJ;
    public final HashMap<Class, WeakReference<IContextItem>> LIZLLL;
    public HashMap<Class<? extends AbstractC822500W8f>, WebXEnv.IExtensionCreateListener> LJ;
    public Map<String, TreeMap<Integer, AbstractC822490W8e>> LJFF;

    static {
        new WeakReference(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZ(AbstractC822500W8f... abstractC822500W8fArr) {
        for (AbstractC822500W8f abstractC822500W8f : abstractC822500W8fArr) {
            Class<?> cls = abstractC822500W8f.getClass();
            if (this.LIZLLL.containsKey(cls)) {
                return;
            }
            LIZJ(cls, abstractC822500W8f);
            abstractC822500W8f.LIZJ();
            abstractC822500W8f.e = abstractC822500W8f.d;
        }
    }

    public final void LIZIZ(LinkedHashSet<Class<? extends AbstractC822500W8f>> linkedHashSet) {
        if (linkedHashSet != null) {
            Iterator<Class<? extends AbstractC822500W8f>> it = linkedHashSet.iterator();
            while (it.hasNext()) {
                Class<? extends AbstractC822500W8f> next = it.next();
                AbstractC822500W8f abstractC822500W8f = (AbstractC822500W8f) C0W98.LIZIZ(next);
                if (abstractC822500W8f != null) {
                    LIZJ(next, abstractC822500W8f);
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("extension init fail: ");
                    sb.append(next);
                    throw new Error(StringBuilderCache.release(sb));
                }
            }
        }
        Iterator it2 = new ArrayList(this.LIZJ).iterator();
        while (it2.hasNext()) {
            IContextItem iContextItem = (IContextItem) it2.next();
            if (iContextItem instanceof AbstractC822500W8f) {
                AbstractC822500W8f abstractC822500W8f2 = (AbstractC822500W8f) iContextItem;
                abstractC822500W8f2.LIZJ();
                abstractC822500W8f2.e = abstractC822500W8f2.d;
            }
        }
    }

    public C0W92(WebXEnv webXEnv, IExtendableControl iExtendableControl) {
        ArrayList<IContextItem> arrayList = new ArrayList<>();
        this.LIZJ = arrayList;
        this.LIZLLL = new HashMap<>();
        this.LIZ = webXEnv;
        this.LIZIZ = iExtendableControl;
        if (iExtendableControl instanceof IContextItem) {
            arrayList.add(iExtendableControl);
            return;
        }
        throw new Error("! extendable instanceof IContextItem");
    }

    public final void LIZJ(Class<? extends AbstractC822500W8f> cls, AbstractC822500W8f abstractC822500W8f) {
        WebXEnv.IExtensionCreateListener iExtensionCreateListener;
        LinkedHashSet<WebXEnv.IExtensionCreateListener> linkedHashSet;
        LinkedHashSet<WebXEnv.IExtensionCreateListener> linkedHashSet2 = this.LIZ.LIZLLL;
        if (linkedHashSet2 != null) {
            Iterator<WebXEnv.IExtensionCreateListener> it = linkedHashSet2.iterator();
            while (it.hasNext()) {
                it.next().LIZ(abstractC822500W8f);
            }
        }
        HashMap<Class<? extends AbstractC822500W8f>, LinkedHashSet<WebXEnv.IExtensionCreateListener>> map = this.LIZ.LJ;
        if (map != null && (linkedHashSet = map.get(cls)) != null) {
            Iterator<WebXEnv.IExtensionCreateListener> it2 = linkedHashSet.iterator();
            while (it2.hasNext()) {
                it2.next().LIZ(abstractC822500W8f);
            }
        }
        HashMap<Class<? extends AbstractC822500W8f>, WebXEnv.IExtensionCreateListener> map2 = this.LJ;
        if (map2 != null && (iExtensionCreateListener = map2.get(cls)) != null) {
            iExtensionCreateListener.LIZ(abstractC822500W8f);
        }
        this.LIZJ.add(abstractC822500W8f);
        this.LIZLLL.put(cls, new WeakReference<>(abstractC822500W8f));
        abstractC822500W8f.a = this;
    }
}
