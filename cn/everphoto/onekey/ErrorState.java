package cn.everphoto.onekey;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class ErrorState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ErrorState[] $VALUES;
    public static final ErrorState DOWNLOAD_SOURCE_ERROR;
    public static final ErrorState DOWNLOAD_TEMPLATE_ERROR;
    public static final ErrorState LOADING_ON_BACK_PRESS;
    public static final ErrorState NO_SELECTED_TEMPLATE;
    public static final ErrorState OTHER_ERROR;
    public static final ErrorState PREPARE_MATERIALS_ERROR;
    public static final ErrorState RECOMMEND_BIM_ERROR;
    public static final ErrorState RECOMMEND_TEMPLATE_EMPTY;
    public static final ErrorState RECOMMEND_TEMPLATE_ERROR;
    public static final ErrorState SUCCESS;
    public final String value;

    public static EnumEntries<ErrorState> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static ErrorState[] values() {
        return (ErrorState[]) $VALUES.clone();
    }

    static {
        ErrorState errorState = new ErrorState("SUCCESS", 0, "");
        SUCCESS = errorState;
        ErrorState errorState2 = new ErrorState("NO_SELECTED_TEMPLATE", 1, "no_selected_template");
        NO_SELECTED_TEMPLATE = errorState2;
        ErrorState errorState3 = new ErrorState("RECOMMEND_BIM_ERROR", 2, "recommend_bim_error");
        RECOMMEND_BIM_ERROR = errorState3;
        ErrorState errorState4 = new ErrorState("RECOMMEND_TEMPLATE_ERROR", 3, "recommend_template_error");
        RECOMMEND_TEMPLATE_ERROR = errorState4;
        ErrorState errorState5 = new ErrorState("RECOMMEND_TEMPLATE_EMPTY", 4, "recommend_template_empty");
        RECOMMEND_TEMPLATE_EMPTY = errorState5;
        ErrorState errorState6 = new ErrorState("DOWNLOAD_TEMPLATE_ERROR", 5, "download_template_error");
        DOWNLOAD_TEMPLATE_ERROR = errorState6;
        ErrorState errorState7 = new ErrorState("DOWNLOAD_SOURCE_ERROR", 6, "download_source_error");
        DOWNLOAD_SOURCE_ERROR = errorState7;
        ErrorState errorState8 = new ErrorState("PREPARE_MATERIALS_ERROR", 7, "prepare_materials_error");
        PREPARE_MATERIALS_ERROR = errorState8;
        ErrorState errorState9 = new ErrorState("LOADING_ON_BACK_PRESS", 8, "loading_on_back_press");
        LOADING_ON_BACK_PRESS = errorState9;
        ErrorState errorState10 = new ErrorState("OTHER_ERROR", 9, "other_error");
        OTHER_ERROR = errorState10;
        ErrorState[] errorStateArr = {errorState, errorState2, errorState3, errorState4, errorState5, errorState6, errorState7, errorState8, errorState9, errorState10};
        $VALUES = errorStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(errorStateArr);
    }

    public static ErrorState valueOf(String str) {
        return (ErrorState) Enum.valueOf(ErrorState.class, str);
    }

    public ErrorState(String str, int i, String str2) {
        this.value = str2;
    }
}
