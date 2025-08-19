package X;

import com.bytedance.ies.tools.prefetch.IConfigProvider;
import com.bytedance.ies.tools.prefetch.UriWrapper;
import java.util.Collection;
import java.util.SortedMap;
import kotlin.Pair;

/* renamed from: X.02LB, reason: invalid class name */
/* loaded from: classes.dex */
public interface C02LB {
    Pair<Collection<C02N3>, SortedMap<String, String>> LIZ(String str);

    Pair<Collection<C02N3>, SortedMap<String, String>> LIZIZ(UriWrapper uriWrapper);

    void updateConfig(IConfigProvider iConfigProvider);
}
