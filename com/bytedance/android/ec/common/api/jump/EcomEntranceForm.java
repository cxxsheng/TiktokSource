package com.bytedance.android.ec.common.api.jump;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public abstract class EcomEntranceForm {
    public final String LIZ;

    public /* synthetic */ EcomEntranceForm(String str, int i) {
        this(str);
    }

    public final String getValue() {
        return this.LIZ;
    }

    public static final class Default extends EcomEntranceForm {
        public static final Default INSTANCE = new Default();

        public Default() {
            super("default", 0);
        }
    }

    public static final class LiveListCard extends EcomEntranceForm {
        public static final LiveListCard INSTANCE = new LiveListCard();

        public LiveListCard() {
            super("live_list_card", 0);
        }
    }

    public static final class LivePopupCard extends EcomEntranceForm {
        public static final LivePopupCard INSTANCE = new LivePopupCard();

        public LivePopupCard() {
            super("live_popup_card", 0);
        }
    }

    public static final class LivePopupRelated extends EcomEntranceForm {
        public static final LivePopupRelated INSTANCE = new LivePopupRelated();

        public LivePopupRelated() {
            super("live_popup_related", 0);
        }
    }

    public static final class ReplayLiveCard extends EcomEntranceForm {
        public static final ReplayLiveCard INSTANCE = new ReplayLiveCard();

        public ReplayLiveCard() {
            super("replay_live_card", 0);
        }
    }

    public static final class ReplayPopupCard extends EcomEntranceForm {
        public static final ReplayPopupCard INSTANCE = new ReplayPopupCard();

        public ReplayPopupCard() {
            super("replay_popup_card", 0);
        }
    }

    public static final class Search extends EcomEntranceForm {
        public static final Search INSTANCE = new Search();

        public Search() {
            super("live_list_card", 0);
        }
    }

    public EcomEntranceForm(String str) {
        this.LIZ = str;
    }

    public static final class Custom extends EcomEntranceForm {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Custom(String value) {
            super(value, 0);
            Intrinsics.checkNotNullParameter(value, "value");
        }
    }
}
