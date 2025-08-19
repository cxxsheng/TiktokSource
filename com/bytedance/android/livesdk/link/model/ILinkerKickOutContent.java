package com.bytedance.android.livesdk.link.model;

import X.C0AUG;
import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface ILinkerKickOutContent extends FlexModel<ILinkerKickOutContent> {
    public static final C0AUG Companion = C0AUG.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    String getFromUserId();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class KickOutSource {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ KickOutSource[] $VALUES;
        public static final KickOutSource FromOrganizer;
        public static final KickOutSource General;
        public static final KickOutSource RTCLeave;
        public static final KickOutSource RTCUnLink;
        public static final KickOutSource Unknown;

        public static EnumEntries<KickOutSource> getEntries() {
            return $ENTRIES;
        }

        public static KickOutSource[] values() {
            return (KickOutSource[]) $VALUES.clone();
        }

        static {
            KickOutSource kickOutSource = new KickOutSource("Unknown", 0);
            Unknown = kickOutSource;
            KickOutSource kickOutSource2 = new KickOutSource("FromOrganizer", 1);
            FromOrganizer = kickOutSource2;
            KickOutSource kickOutSource3 = new KickOutSource("General", 2);
            General = kickOutSource3;
            KickOutSource kickOutSource4 = new KickOutSource("RTCLeave", 3);
            RTCLeave = kickOutSource4;
            KickOutSource kickOutSource5 = new KickOutSource("RTCUnLink", 4);
            RTCUnLink = kickOutSource5;
            KickOutSource[] kickOutSourceArr = {kickOutSource, kickOutSource2, kickOutSource3, kickOutSource4, kickOutSource5};
            $VALUES = kickOutSourceArr;
            $ENTRIES = EnumEntriesKt.enumEntries(kickOutSourceArr);
        }

        public static KickOutSource valueOf(String str) {
            return (KickOutSource) Enum.valueOf(KickOutSource.class, str);
        }

        public KickOutSource(String str, int i) {
        }
    }
}
