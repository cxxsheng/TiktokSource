package com.bytedance.android.livehostapi.business;

import android.content.Context;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public interface IMiddlewareHostSocial extends IService {

    public static final class DefaultImpls {
    }

    void createCommonGroup(Context context, String str, int i, Map<String, String> map, Function1<? super String, Unit> function1);

    void inviteFriendByIM(Context context, IBaseUser iBaseUser, Function1<? super InviteFriendsConfig, Unit> function1);

    void inviteFriendsByIM(Context context, List<? extends InviteFriendsConfig.Friend> list, Function1<? super InviteFriendsConfig, Unit> function1);

    void joinCommonGroup(Context context, String str, String str2, String str3, String str4, int i, Map<String, String> map, Function4<? super Integer, ? super Integer, ? super String, ? super Long, Unit> function4);

    void joinKtvGroup(Context context, String str, String str2, String str3, String str4, int i, Map<String, String> map, Function4<? super Integer, ? super Integer, ? super String, ? super Long, Unit> function4);

    void showInviteFriendActivity(Context context, Function1<? super InviteFriendsConfig, Unit> function1);

    void showInviteFriendsDialog(Context context, Function1<? super InviteFriendsConfig, Unit> function1);

    /* loaded from: classes52.dex */
    public interface InviteFriendsConfig {

        public interface Friend {
            String getUid();

            boolean isNormalUser();

            Boolean isOnline();

            void setEnableInvite(Boolean bool);
        }

        void LIZ(Integer num);

        void setActionType(String str);

        void setEnterFrom(String str);

        void setEnterFromMerge(String str);

        void setEnterMethod(String str);

        void setFunctionType(String str);

        void setHint(String str);

        void setInviteBtnTextDisabled(String str);

        void setInviteBtnTextEnabled(String str);

        void setJoinBtnTextDisabled(String str);

        void setJoinBtnTextEnabled(String str);

        void setListener(Listener listener);

        void setLiveType(String str);

        void setLogPb(String str);

        void setPanelTitle(String str);

        void setRequestId(String str);

        void setRoom(IRoom iRoom);

        void setRoomType(RoomType roomType);

        void setSchema(String str);

        void setShowInnerPush(Boolean bool);

        void setSubtitlePart1(String str);

        void setSubtitlePart2(String str);

        void setTitlePart1(String str);

        void setTitlePart2(String str);

        void setUserListFilter(Function1<? super String, Boolean> function1);

        void setUserType(String str);

        void setVideoId(String str);

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        public static final class RoomType {
            public static final /* synthetic */ EnumEntries $ENTRIES;
            public static final /* synthetic */ RoomType[] $VALUES;
            public static final RoomType AUDIENCE;
            public static final RoomType FAMILIAR_KEV;
            public static final RoomType KTV;
            public static final RoomType SHORT_VIDEO;
            public static final RoomType VIDEO_CHAT;
            public static final RoomType VOICE_CHAT;

            public static EnumEntries<RoomType> getEntries() {
                return $ENTRIES;
            }

            public static RoomType[] values() {
                return (RoomType[]) $VALUES.clone();
            }

            static {
                RoomType roomType = new RoomType("VIDEO_CHAT", 0);
                VIDEO_CHAT = roomType;
                RoomType roomType2 = new RoomType("VOICE_CHAT", 1);
                VOICE_CHAT = roomType2;
                RoomType roomType3 = new RoomType("KTV", 2);
                KTV = roomType3;
                RoomType roomType4 = new RoomType("SHORT_VIDEO", 3);
                SHORT_VIDEO = roomType4;
                RoomType roomType5 = new RoomType("FAMILIAR_KEV", 4);
                FAMILIAR_KEV = roomType5;
                RoomType roomType6 = new RoomType("AUDIENCE", 5);
                AUDIENCE = roomType6;
                RoomType[] roomTypeArr = {roomType, roomType2, roomType3, roomType4, roomType5, roomType6};
                $VALUES = roomTypeArr;
                $ENTRIES = EnumEntriesKt.enumEntries(roomTypeArr);
            }

            public static RoomType valueOf(String str) {
                return (RoomType) Enum.valueOf(RoomType.class, str);
            }

            public RoomType(String str, int i) {
            }
        }

        /* loaded from: classes44.dex */
        public interface Listener {

            /* renamed from: com.bytedance.android.livehostapi.business.IMiddlewareHostSocial$InviteFriendsConfig$Listener$-CC, reason: invalid class name */
            /* loaded from: classes52.dex */
            public final /* synthetic */ class CC {
                public static void $default$onDismiss(Listener listener) {
                }

                public static void $default$onDismiss(Listener listener, Map map) {
                }

                public static void $default$onInvite(Listener listener, List friendList, Function2 callback) {
                    Intrinsics.checkNotNullParameter(friendList, "friendList");
                    Intrinsics.checkNotNullParameter(callback, "callback");
                }

                public static void $default$onShow(Listener listener) {
                }

                public static void $default$onShow(Listener listener, Map map) {
                }
            }

            void onDismiss();

            void onDismiss(Map<String, String> map);

            void onInvite(List<? extends Friend> list, Function2<? super List<? extends Friend>, ? super IRoom, Unit> function2);

            void onShow();

            void onShow(Map<String, String> map);

            public static final class DefaultImpls {
                public static void onDismiss(Listener listener) {
                    listener.onDismiss();
                }

                public static void onShow(Listener listener) {
                    listener.onShow();
                }

                public static void onDismiss(Listener listener, Map<String, String> map) {
                    listener.onDismiss(map);
                }

                public static void onShow(Listener listener, Map<String, String> map) {
                    listener.onShow(map);
                }
            }
        }
    }

    /* renamed from: com.bytedance.android.livehostapi.business.IMiddlewareHostSocial$-CC, reason: invalid class name */
    /* loaded from: classes52.dex */
    public final /* synthetic */ class CC {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void createCommonGroup$default(IMiddlewareHostSocial iMiddlewareHostSocial, Context context, String str, int i, Map map, Function1 function1, int i2, Object obj) {
            if (obj == null) {
                if ((i2 & 8) != 0) {
                    map = null;
                }
                iMiddlewareHostSocial.createCommonGroup(context, str, i, map, function1);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createCommonGroup");
        }
    }
}
