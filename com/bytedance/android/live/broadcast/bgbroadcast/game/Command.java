package com.bytedance.android.live.broadcast.bgbroadcast.game;

import X.C1452550nnG;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes25.dex */
public final class Command {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Command[] $VALUES;
    public static final Command CMD_CLICK_FLOAT_BALL;
    public static final Command CMD_CLICK_GAME_PLAY_TOGETHER_BTN;
    public static final Command CMD_CLICK_GAME_PROMOTE_BTN;
    public static final Command CMD_CLICK_MSG_BTN_CHECKED;
    public static final Command CMD_CLICK_MSG_BTN_UNCHECKED;
    public static final Command CMD_CTRL_MENU_COLLAPSE;
    public static final Command CMD_DRAG_MOVE_END;
    public static final Command CMD_DRAG_MOVE_START;
    public static final Command CMD_DRAG_ONGOING;
    public static final Command CMD_HIDE_MSG_WINDOW;
    public static final Command CMD_LINK_MIC_MSG;
    public static final Command CMD_NEW_COMMON_MSG;
    public static final Command CMD_NEW_REMIND_MSG;
    public static final Command CMD_ORIENTATION_CHANGED;
    public static final Command CMD_READ_REMIND_MSG;
    public static final Command CMD_SNAPPED_TIMER_ENDED;
    public static final Command CMD_TRANSITION_TO_DESTROY;
    public static final Command CMD_TRANSITION_TO_FLOATING;
    public static final Command CMD_TRANSITION_TO_HIDDEN;
    public static final Command CMD_TRANSITION_TO_INIT;
    public static final Command CMD_TRANSITION_TO_SNAPPED;
    public C1452550nnG currentState;
    public Object param;

    public static EnumEntries<Command> getEntries() {
        return $ENTRIES;
    }

    public final C1452550nnG getCurrentState() {
        return this.currentState;
    }

    public final Object getParam() {
        return this.param;
    }

    public static Command[] values() {
        return (Command[]) $VALUES.clone();
    }

    static {
        Command command = new Command("CMD_SNAPPED_TIMER_ENDED", 0);
        CMD_SNAPPED_TIMER_ENDED = command;
        Command command2 = new Command("CMD_HIDE_MSG_WINDOW", 1);
        CMD_HIDE_MSG_WINDOW = command2;
        Command command3 = new Command("CMD_ORIENTATION_CHANGED", 2);
        CMD_ORIENTATION_CHANGED = command3;
        Command command4 = new Command("CMD_NEW_COMMON_MSG", 3);
        CMD_NEW_COMMON_MSG = command4;
        Command command5 = new Command("CMD_NEW_REMIND_MSG", 4);
        CMD_NEW_REMIND_MSG = command5;
        Command command6 = new Command("CMD_READ_REMIND_MSG", 5);
        CMD_READ_REMIND_MSG = command6;
        Command command7 = new Command("CMD_LINK_MIC_MSG", 6);
        CMD_LINK_MIC_MSG = command7;
        Command command8 = new Command("CMD_CLICK_FLOAT_BALL", 7);
        CMD_CLICK_FLOAT_BALL = command8;
        Command command9 = new Command("CMD_CLICK_MSG_BTN_CHECKED", 8);
        CMD_CLICK_MSG_BTN_CHECKED = command9;
        Command command10 = new Command("CMD_CLICK_MSG_BTN_UNCHECKED", 9);
        CMD_CLICK_MSG_BTN_UNCHECKED = command10;
        Command command11 = new Command("CMD_CLICK_GAME_PROMOTE_BTN", 10);
        CMD_CLICK_GAME_PROMOTE_BTN = command11;
        Command command12 = new Command("CMD_CLICK_GAME_PLAY_TOGETHER_BTN", 11);
        CMD_CLICK_GAME_PLAY_TOGETHER_BTN = command12;
        Command command13 = new Command("CMD_CTRL_MENU_COLLAPSE", 12);
        CMD_CTRL_MENU_COLLAPSE = command13;
        Command command14 = new Command("CMD_DRAG_MOVE_START", 13);
        CMD_DRAG_MOVE_START = command14;
        Command command15 = new Command("CMD_DRAG_ONGOING", 14);
        CMD_DRAG_ONGOING = command15;
        Command command16 = new Command("CMD_DRAG_MOVE_END", 15);
        CMD_DRAG_MOVE_END = command16;
        Command command17 = new Command("CMD_TRANSITION_TO_INIT", 16);
        CMD_TRANSITION_TO_INIT = command17;
        Command command18 = new Command("CMD_TRANSITION_TO_HIDDEN", 17);
        CMD_TRANSITION_TO_HIDDEN = command18;
        Command command19 = new Command("CMD_TRANSITION_TO_DESTROY", 18);
        CMD_TRANSITION_TO_DESTROY = command19;
        Command command20 = new Command("CMD_TRANSITION_TO_FLOATING", 19);
        CMD_TRANSITION_TO_FLOATING = command20;
        Command command21 = new Command("CMD_TRANSITION_TO_SNAPPED", 20);
        CMD_TRANSITION_TO_SNAPPED = command21;
        Command[] commandArr = {command, command2, command3, command4, command5, command6, command7, command8, command9, command10, command11, command12, command13, command14, command15, command16, command17, command18, command19, command20, command21};
        $VALUES = commandArr;
        $ENTRIES = EnumEntriesKt.enumEntries(commandArr);
    }

    public final void setCurrentState(C1452550nnG c1452550nnG) {
        this.currentState = c1452550nnG;
    }

    public final void setParam(Object obj) {
        this.param = obj;
    }

    public static Command valueOf(String str) {
        return (Command) Enum.valueOf(Command.class, str);
    }

    public Command(String str, int i) {
    }
}
