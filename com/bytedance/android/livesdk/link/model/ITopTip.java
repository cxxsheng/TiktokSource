package com.bytedance.android.livesdk.link.model;

import X.C268100AVx;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface ITopTip extends FlexModel<ITopTip> {
    public static final C268100AVx Companion = C268100AVx.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    String getSchemeUrl();

    String getTopContent();

    IImageModel getTopImg();

    int getTopTipType();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class TopTipType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ TopTipType[] $VALUES;
        public static final TopTipType TopTipPunish;
        public static final TopTipType TopTipTeamTask;
        public static final TopTipType TopTipUndefined;
        public static final TopTipType TopTipsPeakGuide;

        public static EnumEntries<TopTipType> getEntries() {
            return $ENTRIES;
        }

        public static TopTipType[] values() {
            return (TopTipType[]) $VALUES.clone();
        }

        static {
            TopTipType topTipType = new TopTipType("TopTipUndefined", 0);
            TopTipUndefined = topTipType;
            TopTipType topTipType2 = new TopTipType("TopTipTeamTask", 1);
            TopTipTeamTask = topTipType2;
            TopTipType topTipType3 = new TopTipType("TopTipPunish", 2);
            TopTipPunish = topTipType3;
            TopTipType topTipType4 = new TopTipType("TopTipsPeakGuide", 3);
            TopTipsPeakGuide = topTipType4;
            TopTipType[] topTipTypeArr = {topTipType, topTipType2, topTipType3, topTipType4};
            $VALUES = topTipTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(topTipTypeArr);
        }

        public static TopTipType valueOf(String str) {
            return (TopTipType) Enum.valueOf(TopTipType.class, str);
        }

        public TopTipType(String str, int i) {
        }
    }
}
