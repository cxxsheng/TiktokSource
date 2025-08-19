package X;

import com.bytedance.ilasdk.jni.SearchQuery;
import com.bytedance.ilasdk.jni.SearchResultEx;
import com.bytedance.ilasdk.jni.SearchTagQueryVector;
import java.util.List;
import java.util.Map;

/* renamed from: X.0ybN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public interface InterfaceC1868020ybN<OUTPUT> {
    SearchTagQueryVector LIZ(String str);

    Map LIZIZ(C0QUS c0qus);

    SearchResultEx LIZJ(SearchQuery searchQuery);

    List<OUTPUT> LIZLLL();

    List<OUTPUT> LJ();

    List<OUTPUT> LJFF();

    List<OUTPUT> LJI(SearchQuery searchQuery);

    List<OUTPUT> LJII();

    void destroy();

    List<OUTPUT> search(String str);
}
