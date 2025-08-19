package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.service.model.incentivechat.ChatRelation;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;

/* renamed from: X.0vNC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public interface InterfaceC1743910vNC {
    void LJIIIIZZ(Message message);

    void LJIILIIL(C1855050yGS c1855050yGS, String str, boolean z, Long l);

    void LJIILJJIL(Message message);

    void LJIJJ(String str, boolean z, Function4<? super Boolean, ? super C1855210yGi, ? super Integer, ? super String, Unit> function4);

    void LJJ(long j, ChatRelation chatRelation);

    void LJJI(int i, long j, List list);

    void LJJIFFI(C1855210yGi c1855210yGi, Integer num, String str, long j, String str2);

    void LJJIIZ(boolean z, ChatRelation chatRelation, C1855180yGf c1855180yGf, C1855180yGf c1855180yGf2, C1855750yHa c1855750yHa, C1855750yHa c1855750yHa2);

    void LJJIJ(byte[] bArr, String str, String str2, long j);

    void onSendMessage(Message message);
}
