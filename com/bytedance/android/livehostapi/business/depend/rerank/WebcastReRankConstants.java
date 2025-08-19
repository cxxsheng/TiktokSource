package com.bytedance.android.livehostapi.business.depend.rerank;

/* loaded from: classes52.dex */
public final class WebcastReRankConstants {
    public static final WebcastReRankConstants INSTANCE = new WebcastReRankConstants();
    public static final int LIZ = 1;
    public static final int LIZIZ = 2;
    public static final int LIZJ = 3;
    public static final int LIZLLL = 4;
    public static final int LJ = 5;

    public final int getROOM_TYPE_DEFAULT() {
        return 0;
    }

    public final int getROOM_TYPE_IS_CARD_ROOM() {
        return LJ;
    }

    public final int getROOM_TYPE_IS_GAME_PROM() {
        return LIZJ;
    }

    public final int getROOM_TYPE_IS_MIC() {
        return LIZIZ;
    }

    public final int getROOM_TYPE_IS_MINI_PROG() {
        return LIZLLL;
    }

    public final int getROOM_TYPE_IS_PK() {
        return LIZ;
    }
}
