package X;

import android.view.View;
import com.ss.android.ugc.aweme.discover.model.SearchSugEntity;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0gJJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public interface InterfaceC1164900gJJ {
    void B9();

    void Br(SearchSugEntity searchSugEntity, String str, int i, Function1<? super SearchResultParam, Unit> function1, long j);

    String JK();

    void Tp(SearchSugEntity searchSugEntity, String str, int i, Function1<? super SearchResultParam, Unit> function1, long j, View view);

    String getSearchEnterFrom();

    void jQ(SearchSugEntity searchSugEntity, String str, String str2, String str3, int i);

    void pv(SearchSugEntity searchSugEntity, String str);

    void xy(SearchSugEntity searchSugEntity, String str, int i, String str2, Function1<? super SearchResultParam, Unit> function1);
}
