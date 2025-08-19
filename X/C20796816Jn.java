package X;

import com.ss.android.ugc.aweme.poi.search.model.SearchPoiRequest;

/* renamed from: X.16Jn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20796816Jn {
    public String LIZ;
    public int LIZLLL;
    public String LJFF;
    public boolean LJI;
    public boolean LJII;
    public String LJIIIIZZ;
    public String LJIIIZ;
    public String LJIIJ;
    public String LJIIJJI;
    public int LJIIL;
    public boolean LJIILIIL;
    public String LIZIZ = "";
    public String LIZJ = "";
    public String LJ = "";
    public String LJIILJJIL = "";

    public final SearchPoiRequest LIZ() {
        SearchPoiRequest searchPoiRequest = new SearchPoiRequest();
        searchPoiRequest.setKeyword(this.LIZ);
        searchPoiRequest.setLatitude(this.LIZIZ);
        searchPoiRequest.setLongitude(this.LIZJ);
        searchPoiRequest.setSearchType(this.LIZLLL);
        searchPoiRequest.setCandidateLoc(this.LJ);
        searchPoiRequest.setAwemeId(this.LJFF);
        searchPoiRequest.setAutoRecommendation(this.LJI);
        searchPoiRequest.setForceFinishLastRequest(this.LJII);
        searchPoiRequest.setTopIdsByVideo(this.LJIIIIZZ);
        searchPoiRequest.setHashtags(this.LJIIIZ);
        searchPoiRequest.setCreationId(this.LJIIJ);
        searchPoiRequest.setShootWay(this.LJIIJJI);
        searchPoiRequest.setPoiAnchorTab(this.LJIIL);
        searchPoiRequest.setTagSearchMode(this.LJIILIIL);
        searchPoiRequest.setLastSelectPoiId(this.LJIILJJIL);
        return searchPoiRequest;
    }
}
