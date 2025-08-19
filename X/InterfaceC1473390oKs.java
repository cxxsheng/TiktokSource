package X;

import android.view.View;
import com.bytedance.android.livesdk.wrds.syncdata.openplatform.ExplainCardSupplementInfo;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0oKs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public interface InterfaceC1473390oKs<T> {
    View getExplainCardView();

    Function0<Unit> getOnBtnClickBlock();

    Function0<Unit> getOnClickBlock();

    Function0<Unit> getOnCloseBlock();

    void setData(T t2);

    void setOnBtnClickBlock(Function0<Unit> function0);

    void setOnClickBlock(Function0<Unit> function0);

    void setOnCloseBlock(Function0<Unit> function0);

    void setSupplementInfo(ExplainCardSupplementInfo explainCardSupplementInfo);
}
