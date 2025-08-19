package com.bytedance.android.livesdk.gift.platform.business.effect.assets;

import X.InterfaceC1640970shA;
import X.InterfaceC1641570si8;
import X.InterfaceC21212917t6;
import com.bytedance.android.live.core.resources.IAssetsModel;
import java.util.List;

/* loaded from: classes27.dex */
public interface IAssetsManager extends InterfaceC1641570si8 {
    String AY0(long j);

    boolean Hc0(IAssetsModel iAssetsModel, InterfaceC21212917t6 interfaceC21212917t6, int i);

    String Jf0(long j, boolean z);

    boolean Kg0(long j, InterfaceC21212917t6 interfaceC21212917t6, int i);

    void Mv0(int i, long j, String str, boolean z);

    @Override // X.InterfaceC1641570si8
    String Ui(long j);

    @Override // X.InterfaceC1641570si8
    boolean V9(long j);

    @Override // X.InterfaceC1641570si8
    boolean W3(long j, InterfaceC21212917t6 interfaceC21212917t6, int i, AssetDownloadPriority assetDownloadPriority);

    @Override // X.InterfaceC1641570si8
    IAssetsModel Wa(long j);

    void XV();

    int aB0();

    void fJ(String str);

    @Override // X.InterfaceC1641570si8
    void jb(InterfaceC1640970shA interfaceC1640970shA);

    @Override // X.InterfaceC1641570si8
    void jd(InterfaceC1640970shA interfaceC1640970shA);

    boolean kG0(IAssetsModel iAssetsModel);

    void qp0(int i, String str);

    void wa1(int i, String str, List list, boolean z);
}
