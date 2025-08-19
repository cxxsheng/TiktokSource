package com.bytedance.android.livesdk.chatroom.ui;

import com.bytedance.ies.sdk.widgets.DataCenter;

/* loaded from: classes34.dex */
public final class VSInputPanelAttrs {
    public CharSequence LIZ;
    public String LIZIZ;
    public VSMsgBoardInputConfig LIZJ;
    public int LJ;
    public boolean LJII;
    public DataCenter LJIIJJI;
    public boolean LJIILJJIL;
    public String LIZLLL = "";
    public String LJFF = "";
    public boolean LJI = true;
    public boolean LJIIIIZZ = true;
    public int LJIIIZ = 3;
    public int LJIIJ = 3;
    public String LJIIL = "";
    public String LJIILIIL = "";

    public final CharSequence getContent() {
        return this.LIZ;
    }

    public final int getGradientType() {
        return this.LJ;
    }

    public final String getInputHint() {
        return this.LIZIZ;
    }

    public final int getInputMaxLine() {
        return this.LJIIIZ;
    }

    public final int getInputMinLine() {
        return this.LJIIJ;
    }

    public final VSMsgBoardInputConfig getMsgBoardInputConfig() {
        return this.LIZJ;
    }

    public final String getMsgBoardShowType() {
        return this.LIZLLL;
    }

    public final String getTabName() {
        return this.LJFF;
    }

    public final boolean getTitleAvailable() {
        return this.LJIIIIZZ;
    }

    public final DataCenter getWidgetDataCenter() {
        return this.LJIIJJI;
    }

    public final boolean isPad() {
        return this.LJII;
    }

    public final boolean isPortrait() {
        return this.LJI;
    }

    public final void setContent(CharSequence charSequence) {
        this.LIZ = charSequence;
    }

    public final void setGradientType(int i) {
        this.LJ = i;
    }

    public final void setInputHint(String str) {
        this.LIZIZ = str;
    }

    public final void setInputMaxLine(int i) {
        this.LJIIIZ = i;
    }

    public final void setInputMinLine(int i) {
        this.LJIIJ = i;
    }

    public final void setMsgBoardInputConfig(VSMsgBoardInputConfig vSMsgBoardInputConfig) {
        this.LIZJ = vSMsgBoardInputConfig;
    }

    public final void setMsgBoardShowType(String str) {
        this.LIZLLL = str;
    }

    public final void setPad(boolean z) {
        this.LJII = z;
    }

    public final void setPortrait(boolean z) {
        this.LJI = z;
    }

    public final void setTabName(String str) {
        this.LJFF = str;
    }

    public final void setTitleAvailable(boolean z) {
        this.LJIIIIZZ = z;
    }

    public final void setWidgetDataCenter(DataCenter dataCenter) {
        this.LJIIJJI = dataCenter;
    }
}
