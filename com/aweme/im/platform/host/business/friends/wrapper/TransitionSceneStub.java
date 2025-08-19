package com.aweme.im.platform.host.business.friends.wrapper;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes24.dex */
public final class TransitionSceneStub {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TransitionSceneStub[] $VALUES;
    public static final TransitionSceneStub FAMILIAR_SKYLINE;
    public static final TransitionSceneStub IM_SESSION_AND_CHAT;
    public static final TransitionSceneStub IM_SKYLINE;
    public static final TransitionSceneStub NOTIFICATION;

    public static EnumEntries<TransitionSceneStub> getEntries() {
        return $ENTRIES;
    }

    public static TransitionSceneStub[] values() {
        return (TransitionSceneStub[]) $VALUES.clone();
    }

    static {
        TransitionSceneStub transitionSceneStub = new TransitionSceneStub("FAMILIAR_SKYLINE", 0);
        FAMILIAR_SKYLINE = transitionSceneStub;
        TransitionSceneStub transitionSceneStub2 = new TransitionSceneStub("IM_SKYLINE", 1);
        IM_SKYLINE = transitionSceneStub2;
        TransitionSceneStub transitionSceneStub3 = new TransitionSceneStub("NOTIFICATION", 2);
        NOTIFICATION = transitionSceneStub3;
        TransitionSceneStub transitionSceneStub4 = new TransitionSceneStub("IM_SESSION_AND_CHAT", 3);
        IM_SESSION_AND_CHAT = transitionSceneStub4;
        TransitionSceneStub[] transitionSceneStubArr = {transitionSceneStub, transitionSceneStub2, transitionSceneStub3, transitionSceneStub4};
        $VALUES = transitionSceneStubArr;
        $ENTRIES = EnumEntriesKt.enumEntries(transitionSceneStubArr);
    }

    public static TransitionSceneStub valueOf(String str) {
        return (TransitionSceneStub) Enum.valueOf(TransitionSceneStub.class, str);
    }

    public TransitionSceneStub(String str, int i) {
    }
}
