package com.bytedance.alliance.settings;

import X.C0HY5;
import X.C0HY6;
import X.C0HYB;
import X.C0HYR;
import X.C446240HVb;
import X.C446410HVs;
import X.C446870HXm;
import X.C446890HXo;
import X.C446900HXp;
import X.C447190HYs;
import com.bytedance.push.settings.ISettings;
import com.bytedance.push.settings.annotation.Settings;

@Settings(migrations = {C446890HXo.class}, storageKey = "alliance_sp_online", supportMultiProcess = true)
/* loaded from: classes3.dex */
public interface AllianceOnlineSettings extends ISettings {
    long LIZIZ();

    C0HY6 LIZJ();

    C0HY5 LIZLLL();

    C446240HVb LJFF();

    boolean LJI();

    String LJII();

    int LJIJ();

    C446410HVs LJJIII();

    C0HYB LJJIIJ();

    int LJJIJIIJIL();

    int LJJIL();

    int LJJJ();

    C0HYR LJJJLIIL();

    int LJJL();

    String LJJLIIIJJI();

    int LJJZ();

    boolean LJJZZI();

    C446900HXp LJL();

    boolean LJLI();

    boolean LJLIIIL();

    boolean LJLILLLLZI();

    boolean LJLJJI();

    boolean LJLJL();

    boolean LJLLLL();

    String LJZ();

    int LL();

    C447190HYs LLD();

    C446870HXm LLFFF();

    boolean LLFII();

    boolean allowSyncInSmpWhenProcessIsolate();
}
