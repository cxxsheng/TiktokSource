package X;

import com.ss.android.ugc.aweme.model.SearchGoldFinishLinkInfo;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gIZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1164440gIZ {
    public static final List<String> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"normal_search", "search_sug", "search_history", "recom_search", "default_search_keyword", "hot_search_board", "voice_input_middle_page"});

    public static String LIZ(C1166630gM6 model) {
        SearchGoldFinishLinkInfo searchGoldFinishLinkInfoLJFF;
        String currentGoldTaskType;
        Intrinsics.checkNotNullParameter(model, "model");
        if (model.LJIIIIZZ() == 0) {
            return "";
        }
        if (model.LJIIIZ() == null) {
            return "search";
        }
        Integer numLJIIIZ = model.LJIIIZ();
        int iLJIIIIZZ = model.LJIIIIZZ();
        if ((numLJIIIZ != null && numLJIIIZ.intValue() == iLJIIIIZZ) || (searchGoldFinishLinkInfoLJFF = model.LJFF()) == null || (currentGoldTaskType = searchGoldFinishLinkInfoLJFF.getCurrentGoldTaskType()) == null) {
            return "search";
        }
        return currentGoldTaskType;
    }

    public static boolean LIZIZ(C1166630gM6 c1166630gM6) {
        SearchGoldFinishLinkInfo searchGoldFinishLinkInfoLJFF;
        String searchQuery;
        Integer numLJIIIZ;
        if (c1166630gM6 == null || (searchGoldFinishLinkInfoLJFF = c1166630gM6.LJFF()) == null || (searchQuery = searchGoldFinishLinkInfoLJFF.getSearchQuery()) == null || searchQuery.length() == 0 || c1166630gM6.LJIIIZ() == null) {
            return false;
        }
        Integer numLJIIIZ2 = c1166630gM6.LJIIIZ();
        int iLJIIIIZZ = c1166630gM6.LJIIIIZZ();
        if ((numLJIIIZ2 != null && numLJIIIZ2.intValue() == iLJIIIIZZ) || (numLJIIIZ = c1166630gM6.LJIIIZ()) == null || numLJIIIZ.intValue() != 0) {
            return false;
        }
        return true;
    }
}
