package X;

import android.content.Context;
import android.view.LayoutInflater;
import com.bytedance.ies.ugc.aweme.photos.ab.PhotosFlowPageOpenOpt2AB;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0ta5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1675020ta5 {
    public final Map<String, LayoutInflater> LIZ = new ConcurrentHashMap();
    public InterfaceC1675030ta6 LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11, types: [T, android.view.LayoutInflater] */
    public final LayoutInflater LIZ(Context context, String str) {
        LayoutInflater layoutInflater;
        Map<String, LayoutInflater> map;
        Map<String, LayoutInflater> map2 = this.LIZ;
        T tPut = 0;
        T t2 = 0;
        tPut = 0;
        if (map2 != null) {
            layoutInflater = (LayoutInflater) ((ConcurrentHashMap) map2).get(str);
        } else {
            layoutInflater = null;
        }
        if (layoutInflater == null) {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            synchronized (this) {
                InterfaceC1675030ta6 interfaceC1675030ta6 = this.LIZIZ;
                if (interfaceC1675030ta6 != null) {
                    objectRef.element = interfaceC1675030ta6.LIZ();
                }
            }
            LayoutInflater layoutInflater2 = (LayoutInflater) objectRef.element;
            if (layoutInflater2 != null) {
                if (PhotosFlowPageOpenOpt2AB.LIZ.getInflateLockOpt()) {
                    LayoutInflater layoutInflaterCloneInContext = layoutInflater2.cloneInContext(context);
                    if (layoutInflaterCloneInContext != null) {
                        Map<String, LayoutInflater> map3 = this.LIZ;
                        if (map3 != null) {
                            ((ConcurrentHashMap) map3).put(str, layoutInflaterCloneInContext);
                        }
                        t2 = layoutInflaterCloneInContext;
                    }
                    objectRef.element = t2;
                } else {
                    LayoutInflater layoutInflaterCloneInContext2 = layoutInflater2.cloneInContext(context);
                    if (layoutInflaterCloneInContext2 != null && (map = this.LIZ) != null) {
                        tPut = ((ConcurrentHashMap) map).put(str, layoutInflaterCloneInContext2);
                    }
                    objectRef.element = tPut;
                }
            }
            return (LayoutInflater) objectRef.element;
        }
        return layoutInflater;
    }
}
