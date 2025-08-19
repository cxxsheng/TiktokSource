package com.bytedance.android.live.initialize;

/* loaded from: classes49.dex */
public abstract class WTOExecutePeriod {
    public final String LIZ;
    public long LIZIZ;

    public static final class BOOT_FINISH extends WTOExecutePeriod {
        public static final BOOT_FINISH INSTANCE = new BOOT_FINISH();

        public BOOT_FINISH() {
            super("BOOT_FINISH");
        }
    }

    public static final class COMMON extends WTOExecutePeriod {
        public static final COMMON INSTANCE = new COMMON();

        public COMMON() {
            super("COMMON");
        }
    }

    /* loaded from: classes37.dex */
    public static final class COMPONENT_INJECT extends WTOExecutePeriod {
        public static final COMPONENT_INJECT INSTANCE = new COMPONENT_INJECT();

        public COMPONENT_INJECT() {
            super("COMPONENT_INJECT");
        }
    }

    public static final class ENTER_ROOM_INTERFACE extends WTOExecutePeriod {
        public static final ENTER_ROOM_INTERFACE INSTANCE = new ENTER_ROOM_INTERFACE();

        public ENTER_ROOM_INTERFACE() {
            super("ENTER_ROOM");
        }
    }

    public static final class FIRST_FRAME extends WTOExecutePeriod {
        public static final FIRST_FRAME INSTANCE = new FIRST_FRAME();

        public FIRST_FRAME() {
            super("FIRST_FRAME");
        }
    }

    public static final class FIRST_SCREEN extends WTOExecutePeriod {
        public static final FIRST_SCREEN INSTANCE = new FIRST_SCREEN();

        public FIRST_SCREEN() {
            super("FIRST_SCREEN");
        }
    }

    public static final class INTERACT_PREPARED extends WTOExecutePeriod {
        public static final INTERACT_PREPARED INSTANCE = new INTERACT_PREPARED();

        public INTERACT_PREPARED() {
            super("INTERACT_PREPARED");
        }
    }

    /* loaded from: classes37.dex */
    public static final class LAUNCH extends WTOExecutePeriod {
        public static final LAUNCH INSTANCE = new LAUNCH();

        public LAUNCH() {
            super("LAUNCH");
        }
    }

    public static final class PRE_ENTER_ROOM extends WTOExecutePeriod {
        public static final PRE_ENTER_ROOM INSTANCE = new PRE_ENTER_ROOM();

        public PRE_ENTER_ROOM() {
            super("PRE_ENTER_ROOM");
        }
    }

    public static final class ROOM_CHANGE extends WTOExecutePeriod {
        public static final ROOM_CHANGE INSTANCE = new ROOM_CHANGE();

        public ROOM_CHANGE() {
            super("ROOM_CHANGE");
        }
    }

    public static final class ROOM_EXIT extends WTOExecutePeriod {
        public static final ROOM_EXIT INSTANCE = new ROOM_EXIT();

        public ROOM_EXIT() {
            super("ROOM_EXIT");
        }
    }

    public WTOExecutePeriod(String str) {
        this.LIZ = str;
    }
}
