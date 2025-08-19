package X;

import com.ss.android.ugc.aweme.im.business.chat.feature.input.DrawerConfig;
import com.ss.android.ugc.aweme.rips.RipsUI;
import java.util.HashMap;
import java.util.List;
import java.util.PriorityQueue;
import kotlin.Pair;

/* renamed from: X.0ugv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public interface InterfaceC1717700ugv {
    void bind(DrawerConfig<RipsUI<?, ?>> drawerConfig);

    List<AbstractC1717750uh0> getPlaceHolderInfoList();

    HashMap<Pair<String, Integer>, PriorityQueue<DrawerConfig<RipsUI<?, ?>>>> getPrioritySet();
}
