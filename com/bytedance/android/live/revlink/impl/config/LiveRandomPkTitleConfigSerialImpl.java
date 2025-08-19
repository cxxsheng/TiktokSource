package com.bytedance.android.live.revlink.impl.config;

import X.C07WH;
import X.C1419670mwE;
import X.C17U7;
import X.InterfaceC20983816xF;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.ss.android.ugc.aweme.R;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class LiveRandomPkTitleConfigSerialImpl extends SerializableObjectBase<InterfaceC20983816xF> implements InterfaceC20983816xF, C07WH {
    public final String mExpandScopePopupMessage;
    public final String mGameMatchPopupMessage;
    public final String mPkValuePopupMessage;
    public final String mPopTitleLess;
    public final String mPopTitlePlus;
    public final String mPopTitleZero;
    public final String mWaitedSubTitle;
    public final String mWaitedTitle;
    public final String mWaitingSubTile;
    public final String mWaitingTile;

    @Override // X.InterfaceC20983816xF
    public String getMExpandScopePopupMessage() {
        String strLIZIZ = C1419670mwE.LIZIZ(R.string.__res_0x7f11aad0, new Object[0]);
        FlexDataNode dataNode = getDataNode();
        InterfaceC20983816xF.LLFF.getClass();
        return (String) dataNode.get(C17U7.LJII, strLIZIZ);
    }

    @Override // X.InterfaceC20983816xF
    public String getMGameMatchPopupMessage() {
        String strLIZIZ = C1419670mwE.LIZIZ(R.string.__res_0x7f11aad1, new Object[0]);
        FlexDataNode dataNode = getDataNode();
        InterfaceC20983816xF.LLFF.getClass();
        return (String) dataNode.get(C17U7.LJIIIIZZ, strLIZIZ);
    }

    @Override // X.InterfaceC20983816xF
    public String getMPkValuePopupMessage() {
        String strLIZIZ = C1419670mwE.LIZIZ(R.string.__res_0x7f11aacf, new Object[0]);
        FlexDataNode dataNode = getDataNode();
        InterfaceC20983816xF.LLFF.getClass();
        return (String) dataNode.get(C17U7.LJI, strLIZIZ);
    }

    public String getMPopTitleLess() {
        String strLIZIZ = C1419670mwE.LIZIZ(R.string.__res_0x7f11aacd, new Object[0]);
        FlexDataNode dataNode = getDataNode();
        InterfaceC20983816xF.LLFF.getClass();
        return (String) dataNode.get(C17U7.LJIIIZ, strLIZIZ);
    }

    public String getMPopTitlePlus() {
        String strLIZIZ = C1419670mwE.LIZIZ(R.string.__res_0x7f11aacc, new Object[0]);
        FlexDataNode dataNode = getDataNode();
        InterfaceC20983816xF.LLFF.getClass();
        return (String) dataNode.get(C17U7.LJFF, strLIZIZ);
    }

    public String getMPopTitleZero() {
        String strLIZIZ = C1419670mwE.LIZIZ(R.string.__res_0x7f11aace, new Object[0]);
        FlexDataNode dataNode = getDataNode();
        InterfaceC20983816xF.LLFF.getClass();
        return (String) dataNode.get(C17U7.LJIIJ, strLIZIZ);
    }

    public String getMWaitedSubTitle() {
        String strLIZIZ = C1419670mwE.LIZIZ(R.string.__res_0x7f11aadb, new Object[0]);
        FlexDataNode dataNode = getDataNode();
        InterfaceC20983816xF.LLFF.getClass();
        return (String) dataNode.get(C17U7.LJ, strLIZIZ);
    }

    public String getMWaitedTitle() {
        String strLIZIZ = C1419670mwE.LIZIZ(R.string.__res_0x7f11aadd, new Object[0]);
        FlexDataNode dataNode = getDataNode();
        InterfaceC20983816xF.LLFF.getClass();
        return (String) dataNode.get(C17U7.LIZLLL, strLIZIZ);
    }

    public String getMWaitingSubTile() {
        String strLIZIZ = C1419670mwE.LIZIZ(R.string.__res_0x7f11aadc, new Object[0]);
        FlexDataNode dataNode = getDataNode();
        InterfaceC20983816xF.LLFF.getClass();
        return (String) dataNode.get(C17U7.LIZJ, strLIZIZ);
    }

    public String getMWaitingTile() {
        String strLIZIZ = C1419670mwE.LIZIZ(R.string.__res_0x7f11aade, new Object[0]);
        FlexDataNode dataNode = getDataNode();
        InterfaceC20983816xF.LLFF.getClass();
        return (String) dataNode.get(C17U7.LIZIZ, strLIZIZ);
    }
}
