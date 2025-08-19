package X;

import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.session.pojo.SmartVideoModelSession;
import com.ss.android.ugc.aweme.session.pojo.SmartVideoModelSessionReference;
import com.ss.android.ugc.aweme.smartvideo.SVMediaItem;
import com.ss.ugc.aweme.creative.SmartVideoModel;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.0TMm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C749770TMm implements SmartVideoModelSessionReference {
    public final SmartVideoModel LIZ = new SmartVideoModel(new ArrayList(), new LinkedHashMap(), null, null, new ArrayList(), null, -1, false);

    @Override // com.ss.android.ugc.aweme.session.pojo.SmartVideoModelSessionReference
    public final void runTransaction(InterfaceC732140Sgz interfaceC732140Sgz) {
    }

    @Override // com.ss.android.ugc.aweme.session.pojo.SmartVideoModelSessionReference
    public final boolean getSmartVideoMusicHasChanged() {
        return this.LIZ.getSmartVideoMusicHasChanged();
    }

    @Override // com.ss.android.ugc.aweme.session.pojo.SmartVideoModelSessionReference
    public final int getSmartVideoType() {
        return this.LIZ.getSmartVideoType();
    }

    @Override // com.ss.android.ugc.aweme.session.pojo.SmartVideoModelSessionReference
    public final Map<String, String> getSvExtra() {
        return this.LIZ.getSvExtra();
    }

    @Override // com.ss.android.ugc.aweme.session.pojo.SmartVideoModelSessionReference
    public final List<MediaModel> getSvSelectedMedia() {
        return this.LIZ.getSvSelectedMedia();
    }

    @Override // com.ss.android.ugc.aweme.session.pojo.SmartVideoModelSessionReference
    public final List<SVMediaItem> getSvSelectedTemplateMediaItemList() {
        return this.LIZ.getSvSelectedTemplateMediaItemList();
    }

    @Override // com.ss.android.ugc.aweme.session.pojo.SmartVideoModelSessionReference
    public final String getSvRecommendTemplateList() {
        String svRecommendTemplateList = this.LIZ.getSvRecommendTemplateList();
        if (svRecommendTemplateList == null) {
            return "";
        }
        return svRecommendTemplateList;
    }

    @Override // com.ss.android.ugc.aweme.session.pojo.SmartVideoModelSessionReference
    public final String getSvSelectedTemplate() {
        String svSelectedTemplate = this.LIZ.getSvSelectedTemplate();
        if (svSelectedTemplate == null) {
            return "";
        }
        return svSelectedTemplate;
    }

    @Override // com.ss.android.ugc.aweme.session.pojo.SmartVideoModelSessionReference
    public final String getSvSelectedTemplateTextItemList() {
        String svSelectedTemplateTextItemList = this.LIZ.getSvSelectedTemplateTextItemList();
        if (svSelectedTemplateTextItemList == null) {
            return "";
        }
        return svSelectedTemplateTextItemList;
    }

    @Override // com.ss.android.ugc.aweme.session.pojo.SmartVideoModelSessionReference
    public final SmartVideoModelSession dataSnapshot() {
        SmartVideoModelSession smartVideoModelSession = new SmartVideoModelSession();
        smartVideoModelSession.setSvSelectedMedia(getSvSelectedMedia());
        smartVideoModelSession.setSvExtra(getSvExtra());
        smartVideoModelSession.setSvRecommendTemplateList(getSvRecommendTemplateList());
        smartVideoModelSession.setSvSelectedTemplate(getSvSelectedTemplate());
        smartVideoModelSession.setSvSelectedTemplateMediaItemList(getSvSelectedTemplateMediaItemList());
        smartVideoModelSession.setSvSelectedTemplateTextItemList(getSvSelectedTemplateTextItemList());
        smartVideoModelSession.setSmartVideoType(getSmartVideoType());
        smartVideoModelSession.setSmartVideoMusicHasChanged(getSmartVideoMusicHasChanged());
        return smartVideoModelSession;
    }

    @Override // com.ss.android.ugc.aweme.session.pojo.SmartVideoModelSessionReference
    public final void setSmartVideoMusicHasChanged(boolean z) {
        this.LIZ.setSmartVideoMusicHasChanged(z);
    }

    @Override // com.ss.android.ugc.aweme.session.pojo.SmartVideoModelSessionReference
    public final void setSmartVideoType(int i) {
        this.LIZ.setSmartVideoType(i);
    }

    @Override // com.ss.android.ugc.aweme.session.pojo.SmartVideoModelSessionReference
    public final void setSvExtra(Map<String, String> map) {
        if (map != null) {
            this.LIZ.setSvExtra(map);
        }
    }

    @Override // com.ss.android.ugc.aweme.session.pojo.SmartVideoModelSessionReference
    public final void setSvRecommendTemplateList(String str) {
        this.LIZ.setSvRecommendTemplateList(str);
    }

    @Override // com.ss.android.ugc.aweme.session.pojo.SmartVideoModelSessionReference
    public final void setSvSelectedMedia(List<MediaModel> list) {
        if (list != null) {
            this.LIZ.setSvSelectedMedia(list);
        }
    }

    @Override // com.ss.android.ugc.aweme.session.pojo.SmartVideoModelSessionReference
    public final void setSvSelectedTemplate(String str) {
        this.LIZ.setSvSelectedTemplate(str);
    }

    @Override // com.ss.android.ugc.aweme.session.pojo.SmartVideoModelSessionReference
    public final void setSvSelectedTemplateMediaItemList(List<SVMediaItem> list) {
        if (list != null) {
            this.LIZ.setSvSelectedTemplateMediaItemList(list);
        }
    }

    @Override // com.ss.android.ugc.aweme.session.pojo.SmartVideoModelSessionReference
    public final void setSvSelectedTemplateTextItemList(String str) {
        this.LIZ.setSvSelectedTemplateTextItemList(str);
    }

    @Override // com.ss.android.ugc.aweme.session.pojo.SmartVideoModelSessionReference
    public final SmartVideoModelSession dataSnapshot(String str) {
        SmartVideoModelSession smartVideoModelSession = new SmartVideoModelSession();
        smartVideoModelSession.setSvSelectedMedia(getSvSelectedMedia());
        smartVideoModelSession.setSvExtra(getSvExtra());
        smartVideoModelSession.setSvRecommendTemplateList(getSvRecommendTemplateList());
        smartVideoModelSession.setSvSelectedTemplate(getSvSelectedTemplate());
        smartVideoModelSession.setSvSelectedTemplateMediaItemList(getSvSelectedTemplateMediaItemList());
        smartVideoModelSession.setSvSelectedTemplateTextItemList(getSvSelectedTemplateTextItemList());
        smartVideoModelSession.setSmartVideoType(getSmartVideoType());
        smartVideoModelSession.setSmartVideoMusicHasChanged(getSmartVideoMusicHasChanged());
        return smartVideoModelSession;
    }
}
