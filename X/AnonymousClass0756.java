package X;

import android.content.Context;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.wrsc.WRDSManager;
import java.util.Map;

/* renamed from: X.0756, reason: invalid class name */
/* loaded from: classes34.dex */
public interface AnonymousClass0756 {
    WRDSManager LIZ(long j);

    IMessageManager LIZIZ(Context context, long j, String str, WRDSManager wRDSManager, String str2);

    C07SE LIZJ();

    AnonymousClass0757 LIZLLL();

    void LJFF(IMessageManager iMessageManager, String str);

    void LJII();

    void LJIIIIZZ(IMessageManager iMessageManager);

    void LJIIIZ(IMessageManager iMessageManager, Map<String, String> map);

    void LJIIJ();

    IMessageManager LJIIJJI(DataCenter dataCenter);

    IMessageManager provideSeekMessageManager(Context context, DataCenter dataCenter, boolean z, long j, long j2, int i, long j3);
}
