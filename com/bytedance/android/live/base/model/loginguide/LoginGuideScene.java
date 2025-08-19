package com.bytedance.android.live.base.model.loginguide;

/* loaded from: classes34.dex */
public abstract class LoginGuideScene {
    public final String LIZ;
    public final String LIZIZ;

    public final String getId() {
        return this.LIZ;
    }

    public static final class LiveDefinitionBubble extends LoginGuideScene {
        public static final LiveDefinitionBubble INSTANCE = new LiveDefinitionBubble();

        public LiveDefinitionBubble() {
            super("live_definition_bubble", "live_definition_bubble");
        }
    }

    public LoginGuideScene(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
