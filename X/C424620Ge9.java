package X;

import com.bytedance.als.ui.state.UIEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.inspire.model.SearchSugDetail;
import com.ss.android.ugc.gamora.recorder.inspire.search.InspireSearchPageStatus;
import java.util.List;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ge9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C424620Ge9 {
    public final int LIZ;
    public final Integer LIZIZ;
    public final InspireSearchPageStatus LIZJ;
    public final UIEvent<Boolean> LIZLLL;
    public final UIEvent<Boolean> LJ;
    public final UIEvent<Boolean> LJFF;
    public final List<String> LJI;
    public final Triple<String, List<SearchSugDetail>, String> LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C424620Ge9)) {
            return false;
        }
        C424620Ge9 c424620Ge9 = (C424620Ge9) obj;
        return this.LIZ == c424620Ge9.LIZ && Intrinsics.areEqual(this.LIZIZ, c424620Ge9.LIZIZ) && this.LIZJ == c424620Ge9.LIZJ && Intrinsics.areEqual(this.LIZLLL, c424620Ge9.LIZLLL) && Intrinsics.areEqual(this.LJ, c424620Ge9.LJ) && Intrinsics.areEqual(this.LJFF, c424620Ge9.LJFF) && Intrinsics.areEqual(this.LJI, c424620Ge9.LJI) && Intrinsics.areEqual(this.LJII, c424620Ge9.LJII);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        Integer num = this.LIZIZ;
        return ((((((((((((i + (num == null ? 0 : num.hashCode())) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode()) * 31) + this.LJII.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InspireSearchStates(topMargin=");
        sb.append(this.LIZ);
        sb.append(", screenWidth=");
        sb.append(this.LIZIZ);
        sb.append(", pageStatus=");
        sb.append(this.LIZJ);
        sb.append(", clearInput=");
        sb.append(this.LIZLLL);
        sb.append(", inputFocus=");
        sb.append(this.LJ);
        sb.append(", editHistory=");
        sb.append(this.LJFF);
        sb.append(", searchHistoryList=");
        sb.append(this.LJI);
        sb.append(", searchSugData=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C424620Ge9(int i, Integer num, InspireSearchPageStatus pageStatus, UIEvent<Boolean> clearInput, UIEvent<Boolean> inputFocus, UIEvent<Boolean> editHistory, List<String> searchHistoryList, Triple<String, ? extends List<SearchSugDetail>, String> searchSugData) {
        Intrinsics.checkNotNullParameter(pageStatus, "pageStatus");
        Intrinsics.checkNotNullParameter(clearInput, "clearInput");
        Intrinsics.checkNotNullParameter(inputFocus, "inputFocus");
        Intrinsics.checkNotNullParameter(editHistory, "editHistory");
        Intrinsics.checkNotNullParameter(searchHistoryList, "searchHistoryList");
        Intrinsics.checkNotNullParameter(searchSugData, "searchSugData");
        this.LIZ = i;
        this.LIZIZ = num;
        this.LIZJ = pageStatus;
        this.LIZLLL = clearInput;
        this.LJ = inputFocus;
        this.LJFF = editHistory;
        this.LJI = searchHistoryList;
        this.LJII = searchSugData;
    }

    public static C424620Ge9 LIZ(C424620Ge9 c424620Ge9, Integer num, InspireSearchPageStatus inspireSearchPageStatus, UIEvent uIEvent, UIEvent uIEvent2, UIEvent uIEvent3, List list, Triple triple, int i) {
        int i2;
        Triple searchSugData = triple;
        List searchHistoryList = list;
        UIEvent editHistory = uIEvent3;
        UIEvent inputFocus = uIEvent2;
        UIEvent clearInput = uIEvent;
        InspireSearchPageStatus pageStatus = inspireSearchPageStatus;
        Integer num2 = num;
        if ((i & 1) != 0) {
            i2 = c424620Ge9.LIZ;
        } else {
            i2 = 0;
        }
        if ((i & 2) != 0) {
            num2 = c424620Ge9.LIZIZ;
        }
        if ((i & 4) != 0) {
            pageStatus = c424620Ge9.LIZJ;
        }
        if ((i & 8) != 0) {
            clearInput = c424620Ge9.LIZLLL;
        }
        if ((i & 16) != 0) {
            inputFocus = c424620Ge9.LJ;
        }
        if ((i & 32) != 0) {
            editHistory = c424620Ge9.LJFF;
        }
        if ((i & 64) != 0) {
            searchHistoryList = c424620Ge9.LJI;
        }
        if ((i & 128) != 0) {
            searchSugData = c424620Ge9.LJII;
        }
        c424620Ge9.getClass();
        Intrinsics.checkNotNullParameter(pageStatus, "pageStatus");
        Intrinsics.checkNotNullParameter(clearInput, "clearInput");
        Intrinsics.checkNotNullParameter(inputFocus, "inputFocus");
        Intrinsics.checkNotNullParameter(editHistory, "editHistory");
        Intrinsics.checkNotNullParameter(searchHistoryList, "searchHistoryList");
        Intrinsics.checkNotNullParameter(searchSugData, "searchSugData");
        return new C424620Ge9(i2, num2, pageStatus, clearInput, inputFocus, editHistory, searchHistoryList, searchSugData);
    }
}
