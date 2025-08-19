package X;

import com.ss.android.ugc.aweme.monitor.commands.BuryCommentActionCreator;
import com.ss.android.ugc.aweme.monitor.commands.CommentInnerFlowShowActionCreator;
import com.ss.android.ugc.aweme.monitor.commands.CommentListShowActionCreator;
import com.ss.android.ugc.aweme.monitor.commands.DiggCommentActionCreator;
import com.ss.android.ugc.aweme.monitor.commands.DuplicateMobClickCommentButtonActionCreator;
import com.ss.android.ugc.aweme.monitor.commands.DuplicateMobCloseCommentActionCreator;
import com.ss.android.ugc.aweme.monitor.commands.DuplicateMobPostCommentActionCreator;
import com.ss.android.ugc.aweme.monitor.commands.DuplicateShowKeyboardActionCreator;
import com.ss.android.ugc.aweme.monitor.commands.HighLightTargetCommentActionCreator;
import com.ss.android.ugc.aweme.monitor.commands.KeyboardShowActionCreator;
import com.ss.android.ugc.aweme.monitor.commands.MobClickCommentButtonActionCreator;
import com.ss.android.ugc.aweme.monitor.commands.MobCloseCommentActionCreator;
import com.ss.android.ugc.aweme.monitor.commands.MobCommentDurationActionCreator;
import com.ss.android.ugc.aweme.monitor.commands.MobPostCommentActionCreator;
import com.ss.android.ugc.aweme.monitor.commands.PublishCommentActionCreator;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.1F1e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2304231F1e {
    public static final Map<String, AbstractC2304221F1d> LIZ;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LIZ = linkedHashMap;
        linkedHashMap.put("SHOW_COMMENT_LIST", new CommentListShowActionCreator());
        linkedHashMap.put("SHOW_KEYBOARD_PANEL", new KeyboardShowActionCreator());
        linkedHashMap.put("DUPLICATE_ACTION_SHOW_KEYBOARD", new DuplicateShowKeyboardActionCreator());
        linkedHashMap.put("MOB_COMMENT_LIST", new MobClickCommentButtonActionCreator());
        linkedHashMap.put("DUPLICATE_INVOKE_MOB_CLICK_COMMENT_BUTTON", new DuplicateMobClickCommentButtonActionCreator());
        linkedHashMap.put("MOB_CLOSE_COMMENT", new MobCloseCommentActionCreator());
        linkedHashMap.put("DUPLICATE_MOB_CLOSE_COMMENT", new DuplicateMobCloseCommentActionCreator());
        linkedHashMap.put("MOB_POST_COMMENT", new MobPostCommentActionCreator());
        linkedHashMap.put("DUPLICATE_MOB_POST_COMMENT", new DuplicateMobPostCommentActionCreator());
        linkedHashMap.put("HIGHLIGHT_TARGET_COMMENT", new HighLightTargetCommentActionCreator());
        linkedHashMap.put("MOB_COMMENT_DURATION", new MobCommentDurationActionCreator());
        linkedHashMap.put("PUBLISH_COMMENT", new PublishCommentActionCreator());
        linkedHashMap.put("SHOW_COMMENT_INNER_FLOW_PAGE", new CommentInnerFlowShowActionCreator());
        linkedHashMap.put("DIGG_COMMENT", new DiggCommentActionCreator());
        linkedHashMap.put("BURY_COMMENT", new BuryCommentActionCreator());
    }
}
