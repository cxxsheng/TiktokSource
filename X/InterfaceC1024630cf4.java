package X;

import com.ss.android.ugc.aweme.ability.interf.IAbility;
import com.ss.android.ugc.aweme.familiar.innerview.toptip.UnreadHistoryTip;
import kotlin.Deprecated;
import kotlin.ReplaceWith;

/* renamed from: X.0cf4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public interface InterfaceC1024630cf4 extends IAbility {
    void DG();

    void H81(int i, boolean z);

    int Sm0(String str);

    void Uw0(C1232390i4A c1232390i4A);

    C1024590cf0 Uz();

    @Deprecated(message = "FTFeedOptExp 全量后删除", replaceWith = @ReplaceWith(expression = "FTFeedViewModel.deleteItemByUid", imports = {}))
    void WK(String str);

    C1024650cf6 XT();

    int getCurrentPos();

    UnreadHistoryTip p60();

    void sA0(boolean z);

    C1024770cfI vf0();
}
