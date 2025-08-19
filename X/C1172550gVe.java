package X;

import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.0gVe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1172550gVe {
    public static final Map<String, InterfaceC1172610gVk> LIZ = new LinkedHashMap();

    static {
        LIZIZ(new InterfaceC1172610gVk() { // from class: X.0gNR
            @Override // X.InterfaceC1172610gVk
            public final String getActionName() {
                return "update_keyword";
            }

            @Override // X.InterfaceC1172610gVk
            public final void LIZ(SearchResultParam searchResultParam, Object obj) {
                String str;
                Intrinsics.checkNotNullParameter(searchResultParam, "searchResultParam");
                if (obj instanceof String) {
                    str = (String) obj;
                } else {
                    str = null;
                }
                searchResultParam.setKeyword(str);
            }
        });
        LIZIZ(new InterfaceC1172610gVk() { // from class: X.0gVh
            @Override // X.InterfaceC1172610gVk
            public final String getActionName() {
                return "update_search_from";
            }

            @Override // X.InterfaceC1172610gVk
            public final void LIZ(SearchResultParam searchResultParam, Object obj) {
                String str;
                Intrinsics.checkNotNullParameter(searchResultParam, "searchResultParam");
                boolean z = obj instanceof String;
                String str2 = null;
                if (z) {
                    str = (String) obj;
                } else {
                    str = null;
                }
                searchResultParam.setSearchFrom(str);
                if (z) {
                    str2 = (String) obj;
                }
                searchResultParam.setEnterMethod(str2);
            }
        });
        LIZIZ(new InterfaceC1172610gVk() { // from class: X.0gVf
            @Override // X.InterfaceC1172610gVk
            public final String getActionName() {
                return "update_index";
            }

            @Override // X.InterfaceC1172610gVk
            public final void LIZ(SearchResultParam searchResultParam, Object obj) {
                Intrinsics.checkNotNullParameter(searchResultParam, "searchResultParam");
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
                searchResultParam.setIndex(((Integer) obj).intValue());
            }
        });
        LIZIZ(new InterfaceC1172610gVk() { // from class: X.0gVi
            @Override // X.InterfaceC1172610gVk
            public final String getActionName() {
                return "update_keyword_list";
            }

            @Override // X.InterfaceC1172610gVk
            public final void LIZ(SearchResultParam searchResultParam, Object obj) {
                List<String> list;
                Intrinsics.checkNotNullParameter(searchResultParam, "searchResultParam");
                if (TypeIntrinsics.isMutableList(obj)) {
                    list = (List) obj;
                } else {
                    list = null;
                }
                searchResultParam.setKeywordList(list);
            }
        });
        LIZIZ(new InterfaceC1172610gVk() { // from class: X.0gNO
            @Override // X.InterfaceC1172610gVk
            public final String getActionName() {
                return "update_sub_channel";
            }

            @Override // X.InterfaceC1172610gVk
            public final void LIZ(SearchResultParam searchResultParam, Object obj) {
                Intrinsics.checkNotNullParameter(searchResultParam, "searchResultParam");
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
                searchResultParam.setSubChannel((String) obj);
            }
        });
        LIZIZ(new InterfaceC1172610gVk() { // from class: X.0gVj
            @Override // X.InterfaceC1172610gVk
            public final String getActionName() {
                return "update_client_engine_extra";
            }

            @Override // X.InterfaceC1172610gVk
            public final void LIZ(SearchResultParam searchResultParam, Object obj) {
                String str;
                Intrinsics.checkNotNullParameter(searchResultParam, "searchResultParam");
                if (obj instanceof String) {
                    str = (String) obj;
                } else {
                    str = null;
                }
                searchResultParam.setClientEngineExtra(str);
            }
        });
        LIZIZ(new InterfaceC1172610gVk() { // from class: X.0gVd
            @Override // X.InterfaceC1172610gVk
            public final String getActionName() {
                return "update_double_column_mode";
            }

            @Override // X.InterfaceC1172610gVk
            public final void LIZ(SearchResultParam searchResultParam, Object obj) {
                Intrinsics.checkNotNullParameter(searchResultParam, "searchResultParam");
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
                searchResultParam.setDoubleColumnMode(((Integer) obj).intValue());
            }
        });
        LIZIZ(new InterfaceC1172610gVk() { // from class: X.0gVg
            @Override // X.InterfaceC1172610gVk
            public final String getActionName() {
                return "update_double_column_mode_scene";
            }

            @Override // X.InterfaceC1172610gVk
            public final void LIZ(SearchResultParam searchResultParam, Object obj) {
                Intrinsics.checkNotNullParameter(searchResultParam, "searchResultParam");
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
                searchResultParam.setDoubleColumnModeScene((String) obj);
            }
        });
        LIZIZ(new InterfaceC1172610gVk() { // from class: X.0gNQ
            @Override // X.InterfaceC1172610gVk
            public final String getActionName() {
                return "remove_keyword_list_index";
            }

            @Override // X.InterfaceC1172610gVk
            public final void LIZ(SearchResultParam searchResultParam, Object obj) {
                Intrinsics.checkNotNullParameter(searchResultParam, "searchResultParam");
                List<String> keywordList = searchResultParam.getKeywordList();
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
                keywordList.remove(((Integer) obj).intValue());
            }
        });
    }

    public static InterfaceC1172610gVk LIZ(String actionName) {
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        return (InterfaceC1172610gVk) ((LinkedHashMap) LIZ).get(actionName);
    }

    public static void LIZIZ(InterfaceC1172610gVk interfaceC1172610gVk) {
        LIZ.put(interfaceC1172610gVk.getActionName(), interfaceC1172610gVk);
    }
}
