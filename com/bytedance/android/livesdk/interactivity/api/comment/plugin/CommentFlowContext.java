package com.bytedance.android.livesdk.interactivity.api.comment.plugin;

import X.C1576530r1E;
import X.InterfaceC1575470qzW;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.event.SendSubscribeEmojiEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.live.sdk.message.data.IMessage;
import java.util.Map;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class CommentFlowContext {
    public final long LIZ;
    public final Map<Object, Object> LIZIZ;
    public State LIZJ;
    public final InterfaceC1575470qzW LIZLLL;
    public final CommentScene LJ;
    public CommentInputConfig LJFF;
    public CommentContentType LJI;
    public CommentBusinessType LJII;
    public C1576530r1E LJIIIIZZ;
    public SendSubscribeEmojiEvent LJIIIZ;
    public IMessage LJIIJ;
    public Exception LJIIJJI;
    public long LJIIL;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class State {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ State[] $VALUES;
        public static final State Canceled;
        public static final State Failed;
        public static final State Init;
        public static final State Input;
        public static final State Send;
        public static final State Success;
        public static final State UnHandled;

        public static EnumEntries<State> getEntries() {
            return $ENTRIES;
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }

        static {
            State state = new State("Init", 0);
            Init = state;
            State state2 = new State("Input", 1);
            Input = state2;
            State state3 = new State("Send", 2);
            Send = state3;
            State state4 = new State("Success", 3);
            Success = state4;
            State state5 = new State("Failed", 4);
            Failed = state5;
            State state6 = new State("Canceled", 5);
            Canceled = state6;
            State state7 = new State("UnHandled", 6);
            UnHandled = state7;
            State[] stateArr = {state, state2, state3, state4, state5, state6, state7};
            $VALUES = stateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(stateArr);
        }

        public static State valueOf(String str) {
            return (State) Enum.valueOf(State.class, str);
        }

        public State(String str, int i) {
        }
    }

    public final boolean LIZ() {
        boolean z;
        this.LJIIL = System.currentTimeMillis();
        InterfaceC1575470qzW interfaceC1575470qzW = this.LIZLLL;
        if (interfaceC1575470qzW != null) {
            interfaceC1575470qzW.LJFF(this);
            z = true;
        } else {
            z = false;
            this.LIZJ = State.UnHandled;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(hashCode());
        sb.append("] send, contentType is ");
        sb.append(this.LJI);
        sb.append(", businessType is ");
        sb.append(this.LJII);
        sb.append(", handle state is ");
        sb.append(this.LIZJ);
        ALogger.i("CommentFlowContext", StringBuilderCache.release(sb));
        return z;
    }

    public CommentFlowContext(InterfaceC1575470qzW plugin, CommentEntry entry, CommentScene scene, long j, Map<Object, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(plugin, "plugin");
        Intrinsics.checkNotNullParameter(entry, "entry");
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = j;
        this.LIZIZ = map;
        this.LIZJ = State.Init;
        this.LIZLLL = plugin;
        this.LJ = scene;
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(hashCode());
        sb.append("] create, plugin is ");
        sb.append(plugin.getName());
        sb.append(", entry is ");
        sb.append(entry);
        sb.append(", scene is ");
        sb.append(scene);
        sb.append(", sceneId is ");
        sb.append(j);
        ALogger.i("CommentFlowContext", StringBuilderCache.release(sb));
    }
}
