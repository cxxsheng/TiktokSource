package com.bytedance.android.gamecp.business.download.custommade;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes35.dex */
public final class InstallerStep {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ InstallerStep[] $VALUES;
    public static final InstallerStep CANCEL;
    public static final InstallerStep FAIL;
    public static final InstallerStep INIT;
    public static final InstallerStep INSTALLING;
    public static final InstallerStep PREPARING;
    public static final InstallerStep SUCCESS;
    public final String state;

    public static EnumEntries<InstallerStep> getEntries() {
        return $ENTRIES;
    }

    public final String getState() {
        return this.state;
    }

    public static InstallerStep[] values() {
        return (InstallerStep[]) $VALUES.clone();
    }

    static {
        InstallerStep installerStep = new InstallerStep("INIT", 0, "init");
        INIT = installerStep;
        InstallerStep installerStep2 = new InstallerStep("PREPARING", 1, "preparing");
        PREPARING = installerStep2;
        InstallerStep installerStep3 = new InstallerStep("INSTALLING", 2, "installing");
        INSTALLING = installerStep3;
        InstallerStep installerStep4 = new InstallerStep("CANCEL", 3, "cancel");
        CANCEL = installerStep4;
        InstallerStep installerStep5 = new InstallerStep("SUCCESS", 4, "success");
        SUCCESS = installerStep5;
        InstallerStep installerStep6 = new InstallerStep("FAIL", 5, "fail");
        FAIL = installerStep6;
        InstallerStep[] installerStepArr = {installerStep, installerStep2, installerStep3, installerStep4, installerStep5, installerStep6};
        $VALUES = installerStepArr;
        $ENTRIES = EnumEntriesKt.enumEntries(installerStepArr);
    }

    public static InstallerStep valueOf(String str) {
        return (InstallerStep) Enum.valueOf(InstallerStep.class, str);
    }

    public InstallerStep(String str, int i, String str2) {
        this.state = str2;
    }
}
