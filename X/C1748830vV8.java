package X;

import android.net.Uri;
import com.aweme.im.platform.host.business.crossplatform.GroupMemberTagInfo;
import com.bd.im.model.group.tag.TagItem;
import com.bd.im.model.group.tag.UserTagLevel;
import com.bd.im.model.group.tag.UserTagModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager;
import com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagManager;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0vV8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1748830vV8 {
    public static AbstractC1748840vV9 LIZ(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        int iHashCode = scene.hashCode();
        if (iHashCode != -891990146) {
            if (iHashCode != 85804597) {
                if (iHashCode == 1418300873 && scene.equals("pet_elf_invite")) {
                    return new C1748850vVA() { // from class: X.0vVC
                        @Override // X.C1748850vVA
                        public final String LIZJ() {
                            return "pet_elf_invite";
                        }
                    };
                }
                return null;
            }
            if (scene.equals("group_member_tag")) {
                return new AbstractC1748840vV9() { // from class: X.0vV7
                    @Override // X.AbstractC1748840vV9
                    public final JSONObject LIZ(C1748860vVB params) throws JSONException {
                        String queryParameter;
                        String queryParameter2;
                        boolean z;
                        String queryParameter3;
                        UserTagLevel userTagLevel;
                        Map<String, UserTagModel> tagModelMap;
                        UserTagModel userTagModel;
                        Intrinsics.checkNotNullParameter(params, "params");
                        Uri uri = params.LIZLLL;
                        if (uri != null) {
                            queryParameter = uri.getQueryParameter("conversation_id");
                        } else {
                            queryParameter = null;
                        }
                        Uri uri2 = params.LIZLLL;
                        if (uri2 != null) {
                            queryParameter2 = uri2.getQueryParameter("member_uid");
                        } else {
                            queryParameter2 = null;
                        }
                        boolean z2 = false;
                        if (queryParameter != null && queryParameter.length() != 0) {
                            z = false;
                        } else {
                            z = true;
                        }
                        if (!z) {
                            if (queryParameter2 == null || queryParameter2.length() == 0) {
                                z2 = true;
                            }
                            if (!z2) {
                                try {
                                    GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
                                    IMMember iMMemberLJII = GroupMemberManager.LJII(Long.parseLong(queryParameter2), queryParameter, "GroupMemberTagFetcher", null);
                                    TagItem tagItemLIZJ = GroupMemberTagManager.LIZJ(queryParameter, null);
                                    Uri uri3 = params.LIZLLL;
                                    if (uri3 != null) {
                                        queryParameter3 = uri3.getQueryParameter("tag_key");
                                    } else {
                                        queryParameter3 = null;
                                    }
                                    GroupMemberTagInfo groupMemberTagInfo = new GroupMemberTagInfo();
                                    groupMemberTagInfo.setMemberUid(queryParameter2);
                                    groupMemberTagInfo.setTagKey(queryParameter3);
                                    if (iMMemberLJII == null || (tagModelMap = iMMemberLJII.getTagModelMap()) == null || (userTagModel = tagModelMap.get(queryParameter3)) == null) {
                                        userTagLevel = null;
                                    } else {
                                        userTagLevel = userTagModel.getUserTagLevel();
                                    }
                                    groupMemberTagInfo.setUserTagLevel(userTagLevel);
                                    groupMemberTagInfo.setTagItem(tagItemLIZJ);
                                    JSONObject jSONObject = new JSONObject();
                                    jSONObject.put("group_member_tag_info", FormatExtensionKtKt.toJSONString(groupMemberTagInfo));
                                    return jSONObject;
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.aw.i.pla.hos.bu.cro1.GroupMemberTagFetcher", "gclid", "java/lang/Exception", ProfileManager.VERSION);
                                }
                            }
                        }
                        return null;
                    }
                };
            }
            return null;
        }
        if (scene.equals("streak")) {
            return new C1748850vVA() { // from class: X.0vVD
                @Override // X.C1748850vVA
                public final String LIZJ() {
                    return "streak";
                }
            };
        }
        return null;
    }
}
