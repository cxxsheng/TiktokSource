package X;

import com.ss.android.ugc.aweme.localize.core.storage.memory.MemoryCacheState;
import java.util.List;

/* renamed from: X.0EkM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public interface InterfaceC377510EkM<V> {
    void LIZIZ(List<? extends V> list);

    Integer LIZJ();

    void LIZLLL(List<? extends V> list, boolean z);

    int count();

    void delete(List<String> list);

    void deleteAll();

    MemoryCacheState getState();

    V query(String str);
}
